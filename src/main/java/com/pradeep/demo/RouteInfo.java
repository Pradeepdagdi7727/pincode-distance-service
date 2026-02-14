package com.pradeep.demo;

import jakarta.persistence.*;

@Entity
public class RouteInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromPincode;
    private String toPincode;
    private String distance;
    private String duration;

    public RouteInfo() {}

    public Long getId() { return id; }

    public String getFromPincode() { return fromPincode; }
    public void setFromPincode(String fromPincode) { this.fromPincode = fromPincode; }

    public String getToPincode() { return toPincode; }
    public void setToPincode(String toPincode) { this.toPincode = toPincode; }

    public String getDistance() { return distance; }
    public void setDistance(String distance) { this.distance = distance; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
}