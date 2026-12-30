package com.smartparking.controller;

import java.time.Clock;
import java.util.List;

import com.smartparking.model.ParkingSession;
import com.smartparking.model.ParkingSpace;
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
		List<ParkingSession> active = sessionRepository.findActive();
		spaceRepository.findAll().stream()
				.filter(space -> isFree(space, active))
				.findFirst()
				.ifPresentOrElse(
						space -> startSession(plate, space),
						() -> view.showError("No parking space available"));
	}

	private boolean isFree(ParkingSpace space, List<ParkingSession> active) {
		return active.stream().noneMatch(session -> session.spaceId().equals(space.id()));
	}

	private void startSession(String plate, ParkingSpace space) {
		ParkingSession session = new ParkingSession(plate, space.id(), clock.instant());
		sessionRepository.save(session);
		view.showSessionStarted(session);
	}
}