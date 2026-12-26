package com.jsp.ParkingDemo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.ParkingDemo.entity.Parking;
import com.jsp.ParkingDemo.repo.ParkingSpaceRepo;

@Controller
@RestController
public class ParkingController<ZoneAvailability> {
	 private  ParkingSpaceRepo repo;

	    public ParkingController(ParkingSpaceRepo repo) {
	        this.repo = repo;
	    }

	    @GetMapping("/{zoneId}/availability")
	    public ResponseEntity<ZoneAvailability> getAvailability(@PathVariable long zoneId) {

	    
	        if (zoneId <= 0) {
	            return ResponseEntity.badRequest().build();
	        }

	        List<Parking> spaces = repo.findByZoneId(zoneId);
			return null;

	    }
}
