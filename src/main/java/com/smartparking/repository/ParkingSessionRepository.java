package com.smartparking.repository;

import java.util.List;

import com.smartparking.model.ParkingSession;

public interface ParkingSessionRepository {

	List<ParkingSession> findActive();

	void save(ParkingSession session);
}