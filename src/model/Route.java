package model;

import java.time.LocalTime;

/**
 - A bus route with its stops, departure time and number of seats.
 */
public class Route {

    private String name;
    private String[] stops;
    private LocalTime departureTime;
    private int seats;

    public Route(String name, String[] stops, LocalTime departureTime, int seats) {
        this.name = name;
        this.stops = stops;
        this.departureTime = departureTime;
        this.seats = seats;
    }

    public String getName() {
        return name;
    }

    public String[] getStops() {
        return stops;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public int getSeats() {
        return seats;
    }

    // The dropdown and table show the route by its name.
    @Override
    public String toString() {
        return name;
    }
}
