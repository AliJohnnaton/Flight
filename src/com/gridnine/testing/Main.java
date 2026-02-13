package com.gridnine.testing;

import com.gridnine.testing.model.FlightBuilder;
import com.gridnine.testing.filter.ArrivalBeforeDepartureFilter;
import com.gridnine.testing.filter.DepartureBeforeNowFilter;
import com.gridnine.testing.filter.GroundTimeMoreThanTwoHoursFilter;
import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightFilterService;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Flight> flights = FlightBuilder.createFlights();

        System.out.println("Исходный список:");
        flights.forEach(System.out::println);

        System.out.println("\n1. Исключаем вылеты до текущего момента:");
        FlightFilterService.filterFlights(
                flights,
                new DepartureBeforeNowFilter()
        ).forEach(System.out::println);

        System.out.println("\n2. Исключаем сегменты с прилётом раньше вылета:");
        FlightFilterService.filterFlights(
                flights,
                new ArrivalBeforeDepartureFilter()
        ).forEach(System.out::println);

        System.out.println("\n3. Исключаем перелёты с временем на земле > 2 часов:");
        FlightFilterService.filterFlights(
                flights,
                new GroundTimeMoreThanTwoHoursFilter()
        ).forEach(System.out::println);
    }
}
