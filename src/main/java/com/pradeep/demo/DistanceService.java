package com.pradeep.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class DistanceService {

    private final RouteRepository routeRepository;
    private final RestTemplate restTemplate;

    @Value("${google.api.key}")
    private String apiKey;

    public DistanceService(RouteRepository routeRepository,
                           RestTemplate restTemplate) {
        this.routeRepository = routeRepository;
        this.restTemplate = restTemplate;
    }

    public DistanceResponse calculateDistance(DistanceRequest request) {

        validateRequest(request);

        
        RouteInfo existingRoute = routeRepository
                .findByFromPincodeAndToPincode(
                        request.getFromPincode(),
                        request.getToPincode()
                );

        if (existingRoute != null) {
            return new DistanceResponse(
                    existingRoute.getDistance(),
                    existingRoute.getDuration()
            );
        }

        String url = buildGoogleUrl(
                request.getFromPincode(),
                request.getToPincode()
        );

        
        Map<String, Object> response =
                restTemplate.getForObject(url, Map.class);

        if (response == null || !"OK".equals(response.get("status"))) {
            throw new RuntimeException("Failed to fetch data from Google API");
        }

       
        List<Map<String, Object>> rows =
                (List<Map<String, Object>>) response.get("rows");

        if (rows == null || rows.isEmpty()) {
            throw new RuntimeException("No routes found");
        }

        Map<String, Object> firstRow = rows.get(0);

        List<Map<String, Object>> elements =
                (List<Map<String, Object>>) firstRow.get("elements");

        if (elements == null || elements.isEmpty()) {
            throw new RuntimeException("No distance elements found");
        }

        Map<String, Object> element = elements.get(0);

        if (!"OK".equals(element.get("status"))) {
            throw new RuntimeException("Invalid route between pincodes");
        }

        Map<String, Object> distanceMap =
                (Map<String, Object>) element.get("distance");

        Map<String, Object> durationMap =
                (Map<String, Object>) element.get("duration");

        String distance = distanceMap.get("text").toString();
        String duration = durationMap.get("text").toString();

    
        RouteInfo route = new RouteInfo();
        route.setFromPincode(request.getFromPincode());
        route.setToPincode(request.getToPincode());
        route.setDistance(distance);
        route.setDuration(duration);

        routeRepository.save(route);

        return new DistanceResponse(distance, duration);
    }

   

    private String buildGoogleUrl(String from, String to) {
        return "https://maps.googleapis.com/maps/api/distancematrix/json"
                + "?origins=" + from + ",India"
                + "&destinations=" + to + ",India"
                + "&key=" + apiKey;
    }

    private void validateRequest(DistanceRequest request) {
        if (request.getFromPincode() == null ||
                request.getToPincode() == null ||
                request.getFromPincode().isBlank() ||
                request.getToPincode().isBlank()) {
            throw new IllegalArgumentException("Pincodes cannot be empty");
        }

        if (request.getFromPincode().equals(request.getToPincode())) {
            throw new IllegalArgumentException("Both pincodes cannot be same");
        }
    }

    public List<RouteInfo> getAllRoutes() {
        return routeRepository.findAll();
    }
}