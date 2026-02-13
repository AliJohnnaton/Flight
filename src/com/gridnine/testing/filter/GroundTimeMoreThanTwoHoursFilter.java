package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;

import java.time.Duration;

public class GroundTimeMoreThanTwoHoursFilter implements FlightFilter {

    @Override
    public boolean test(Flight flight) {

        long totalGroundMinutes = 0;

        var segments = flight.getSegments();

        for (int i = 0; i < segments.size() - 1; i++) {
            var currentArrival = segments.get(i).getArrivalDate();
            var nextDeparture = segments.get(i + 1).getDepartureDate();

            totalGroundMinutes +=
                    Duration.between(currentArrival, nextDeparture).toMinutes();
        }

        return totalGroundMinutes <= 120;
    }
}
