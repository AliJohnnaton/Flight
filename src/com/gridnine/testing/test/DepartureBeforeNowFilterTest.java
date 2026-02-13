package com.gridnine.testing.test;

import com.gridnine.testing.filter.DepartureBeforeNowFilter;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.FlightBuilder;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DepartureBeforeNowFilterTest {

    @Test
    void shouldExcludeFlightsDepartingInPast() {
        List<Flight> flights = FlightBuilder.createFlights();
        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();

        List<Flight> result = flights.stream()
                .filter(filter::test)
                .toList();

        // В тестовом наборе 1 перелёт в прошлом
        assertEquals(5, result.size());
    }
}