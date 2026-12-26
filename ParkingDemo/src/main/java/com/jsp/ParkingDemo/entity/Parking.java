package com.jsp.ParkingDemo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Parking {
	
	@Id
	private long zone_id;
	private String name;
	private String free;
	private String total;
	
	public Parking() {
	}

	public Parking(long zone_id, String name, String free, String total) {
		super();
		this.zone_id = zone_id;
		this.name = name;
		this.free = free;
		this.total = total;
	}

	public long getZone_id() {
		return zone_id;
	}

	public void setZone_id(long zone_id) {
		this.zone_id = zone_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFree() {
		return free;
	}

	public void setFree(String free) {
		this.free = free;
	}

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}
	
	
}
