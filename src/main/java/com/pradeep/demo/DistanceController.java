package com.pradeep.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DistanceController {

    private final DistanceService distanceService;

    public DistanceController(DistanceService distanceService){
        this.distanceService = distanceService;
    }

    @PostMapping("/distance")
    public DistanceResponse getDistance(@RequestBody DistanceRequest request){
        return distanceService.calculateDistance(request);
    }

    @GetMapping("/routes")
    public List<RouteInfo> getAllRoutes(){
        return distanceService.getAllRoutes();
    }
}