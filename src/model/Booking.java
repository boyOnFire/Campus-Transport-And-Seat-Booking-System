package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** 
 - A seat booked by a student on a route for one day.
 - This is the main entity of the app (Create, Read, Update, Delete). */
 
public class Booking {

    private int id;
    private String studentId;
    private String studentName;
    private Route route;
    private String stop;
    private LocalDate travelDate;

    public Booking(int id, String studentId, String studentName, Route route, String stop, LocalDate travelDate) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.route = route;
        this.stop = stop;
        this.travelDate = travelDate;
    }

    // A booking can only be changed or cancelled up to 2 hours before the bus leaves.
    public boolean canBeChanged() {
        LocalDateTime departure = LocalDateTime.of(travelDate, route.getDepartureTime());
        LocalDateTime lastChance = departure.minusHours(2);
        return LocalDateTime.now().isBefore(lastChance);
    }

    public int getId() {
        return id;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Route getRoute() {
        return route;
    }

    public String getStop() {
        return stop;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public void setStop(String stop) {
        this.stop = stop;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }
}
