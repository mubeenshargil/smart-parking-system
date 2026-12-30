package com.smartparking.controller;

import static java.util.Arrays.asList;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.smartparking.model.ParkingSession;
import com.smartparking.model.ParkingSpace;
import com.smartparking.repository.ParkingSessionRepository;
import com.smartparking.repository.ParkingSpaceRepository;
import com.smartparking.view.ParkingView;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

public class ParkingControllerTest {

	private static final Instant NOW = Instant.parse("2026-01-01T10:00:00Z");

	@Mock
	private ParkingSpaceRepository spaceRepository;

	@Mock
	private ParkingSessionRepository sessionRepository;

	@Mock
	private ParkingView view;

	private ParkingController controller;

	private AutoCloseable closeable;

	@Before
	public void setup() {
		closeable = MockitoAnnotations.openMocks(this);
		controller = new ParkingController(spaceRepository, sessionRepository, view,
				Clock.fixed(NOW, ZoneOffset.UTC));
	}

	@After
	public void releaseMocks() throws Exception {
		closeable.close();
	}

	@Test
	public void testRecordEntryAllocatesTheFirstFreeSpace() {
		when(sessionRepository.findActive())
				.thenReturn(asList(new ParkingSession("OTHER", "A1", NOW)));
		when(spaceRepository.findAll())
				.thenReturn(asList(new ParkingSpace("A1"), new ParkingSpace("A2"), new ParkingSpace("A3")));

		controller.recordEntry("AB123CD");

		ParkingSession expected = new ParkingSession("AB123CD", "A2", NOW);
		InOrder order = inOrder(sessionRepository, view);
		order.verify(sessionRepository).save(expected);
		order.verify(view).showSessionStarted(expected);
	}
	

	@Test
	public void testRecordEntryWhenNoSpaceIsFree() {
		when(sessionRepository.findActive())
				.thenReturn(asList(new ParkingSession("OTHER", "A1", NOW)));
		when(spaceRepository.findAll())
				.thenReturn(asList(new ParkingSpace("A1")));

		controller.recordEntry("AB123CD");

		verify(view).showError("No parking space available");
		verify(sessionRepository, never()).save(any());
	}
	
	@Test
	public void testRecordEntryWhenVehicleIsAlreadyParked() {
		when(sessionRepository.findActive())
				.thenReturn(asList(new ParkingSession("AB123CD", "A1", NOW)));
		when(spaceRepository.findAll())
				.thenReturn(asList(new ParkingSpace("A1"), new ParkingSpace("A2")));

		controller.recordEntry("AB123CD");

		verify(view).showError("Vehicle already parked: AB123CD");
		verify(sessionRepository, never()).save(any());
	}
}
