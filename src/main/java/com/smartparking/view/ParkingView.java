package com.smartparking.view;

import com.smartparking.model.ParkingSession;

public interface ParkingView {

	void showSessionStarted(ParkingSession session);

	void showError(String message);
}