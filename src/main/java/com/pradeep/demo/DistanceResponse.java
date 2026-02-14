package com.pradeep.demo;

public class DistanceResponse {

    private String distance;
    private String duration;

    public DistanceResponse(String distance, String duration) {
        this.distance = distance;
        this.duration = duration;
    }

    public String getDistance() {
        return distance;
    }

    public String getDuration() {
        return duration;
    }
}