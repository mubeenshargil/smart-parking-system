package com.smartparking.model;

import java.time.Instant;

public record ParkingSession(String plate, String spaceId, Instant entryTime) {
}