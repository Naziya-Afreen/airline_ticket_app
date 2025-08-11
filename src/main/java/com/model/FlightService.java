package com.model;
import java.util.*;

public class FlightService {

    private Map<String, Integer> flightSeats = new HashMap<>();

    public FlightService() {
        flightSeats.put("FL123", 2);
        flightSeats.put("FL456", 0);
    }

    public boolean isAvailable(String flightId) {
        return flightSeats.containsKey(flightId) && flightSeats.get(flightId) > 0;
    }

    public void reserveSeat(String flightId) {
        if (isAvailable(flightId)) {
            flightSeats.put(flightId, flightSeats.get(flightId) - 1);
        }
    }
}
