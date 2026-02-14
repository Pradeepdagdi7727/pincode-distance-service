package com.pradeep.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<RouteInfo, Long> {

    RouteInfo findByFromPincodeAndToPincode(String from, String to);
}