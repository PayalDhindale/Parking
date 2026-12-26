package com.jsp.ParkingDemo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jsp.ParkingDemo.entity.Parking;


@Repository
public interface ParkingSpaceRepo extends JpaRepository<Parking, Integer>{

	@Query
    List<Parking> findByZoneId(Long zoneId);

	@Query
    long countByZoneId(Long zoneId);


}
