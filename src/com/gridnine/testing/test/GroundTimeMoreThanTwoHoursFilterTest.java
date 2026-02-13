package com.gridnine.testing.test;

import com.gridnine.testing.filter.GroundTimeMoreThanTwoHoursFilter;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.FlightBuilder;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GroundTimeMoreThanTwoHoursFilterTest {

    @Test
    void shouldExcludeFlightsWithGroundTimeMoreThanTwoHours() {
        List<Flight> flights = FlightBuilder.createFlights();
        GroundTimeMoreThanTwoHoursFilter filter =
                new GroundTimeMoreThanTwoHoursFilter();

        List<Flight> result = flights.stream()
                .filter(filter::test)
                .toList();

        // В тестовом наборе 2 перелёта с долгим ожиданием
        assertEquals(4, result.size());
    }
}