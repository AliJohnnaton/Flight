package com.gridnine.testing.service;

import com.gridnine.testing.filter.FlightFilter;
import com.gridnine.testing.model.Flight;

import java.util.List;

public class FlightFilterService {

    public static List<Flight> filterFlights(
            List<Flight> flights,
            FlightFilter filter) {

        return flights.stream()
                .filter(filter::test)
                .toList();
    }
}
