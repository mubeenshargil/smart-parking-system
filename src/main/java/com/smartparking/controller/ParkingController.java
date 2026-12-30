package com.smartparking.controller;

import java.time.Clock;

import com.smartparking.repository.ParkingSessionRepository;
import com.smartparking.repository.ParkingSpaceRepository;
import com.smartparking.view.ParkingView;

public class ParkingController {

	private final ParkingSpaceRepository spaceRepository;
	private final ParkingSessionRepository sessionRepository;
	private final ParkingView view;
	private final Clock clock;

	public ParkingController(ParkingSpaceRepository spaceRepository,
			ParkingSessionRepository sessionRepository, ParkingView view, Clock clock) {
		this.spaceRepository = spaceRepository;
		this.sessionRepository = sessionRepository;
		this.view = view;
		this.clock = clock;
	}

	public void recordEntry(String plate) {
	}
}