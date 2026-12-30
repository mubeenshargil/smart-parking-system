package com.smartparking.repository;

import java.util.List;

import com.smartparking.model.ParkingSpace;

public interface ParkingSpaceRepository {

	/** Returns all parking spaces, ordered by id. */
	List<ParkingSpace> findAll();
}