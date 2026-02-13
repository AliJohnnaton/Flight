package com.gridnine.testing.test;

import com.gridnine.testing.filter.ArrivalBeforeDepartureFilter;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.FlightBuilder;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrivalBeforeDepartureFilterTest {

    @Test
    void shouldExcludeSegmentsWithArrivalBeforeDeparture() {
        List<Flight> flights = FlightBuilder.createFlights();
        ArrivalBeforeDepartureFilter filter =
                new ArrivalBeforeDepartureFilter();

        List<Flight> result = flights.stream()
                .filter(filter::test)
                .toList();

        // В тестовом наборе 1 перелёт с неправильными датами
        assertEquals(5, result.size());
    }
}