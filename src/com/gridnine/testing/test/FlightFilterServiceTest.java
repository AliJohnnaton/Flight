package com.gridnine.testing.test;

import com.gridnine.testing.filter.DepartureBeforeNowFilter;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.FlightBuilder;
import com.gridnine.testing.service.FlightFilterService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FlightFilterServiceTest {

    @Test
    void serviceShouldApplyFilterCorrectly() {
        List<Flight> flights = FlightBuilder.createFlights();

        List<Flight> result = FlightFilterService
                .filterFlights(flights,
                        new DepartureBeforeNowFilter());

        assertEquals(5, result.size());
    }
}
