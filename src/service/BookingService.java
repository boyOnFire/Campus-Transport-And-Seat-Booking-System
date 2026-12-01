package service;

import java.time.LocalDate;
import java.util.List;
import model.Booking;
import model.Route;
import repository.BookingRepository;

/**
 * Add, view, update and delete bookings, and check the booking rules.
 */
public class BookingService {

    private BookingRepository repository;
    private BookingValidator validator;
    private int nextId = 1;

    // The repository is passed in, so this class only knows the interface (Dependency Inversion).
    public BookingService(BookingRepository repository, BookingValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    // CREATE
    public void addBooking(String studentId, String studentName, Route route, String stop, String dateText) {
        studentId = studentId.trim().toUpperCase();
        studentName = studentName.trim();
        validator.checkStudent(studentId, studentName);
        LocalDate date = validator.checkDate(dateText.trim());
        checkRules(0, studentId, route, date);

        repository.add(new Booking(nextId, studentId, studentName, route, stop, date));
        nextId++;
    }

    // READ
    public List<Booking> getAllBookings() {
        return repository.getAll();
    }

    public Booking getBooking(int id) {
        return repository.findById(id);
    }

    // UPDATE: the route, stop and date can change, but not the student.
    public void updateBooking(int id, Route route, String stop, String dateText) {
        Booking booking = repository.findById(id);
        if (!booking.canBeChanged()) {
            throw new IllegalArgumentException("A booking can only be changed up to 2 hours before the bus leaves.");
        }
        LocalDate date = validator.checkDate(dateText.trim());
        checkRules(id, booking.getStudentId(), route, date);

        booking.setRoute(route);
        booking.setStop(stop);
        booking.setTravelDate(date);
        repository.update(booking);
    }

    // DELETE
    public void deleteBooking(int id) {
        Booking booking = repository.findById(id);
        if (!booking.canBeChanged()) {
            throw new IllegalArgumentException("A booking can only be cancelled up to 2 hours before the bus leaves.");
        }
        repository.delete(id);
    }

    // Checks that the student has no other booking that day and the bus isn't full.
    // skipId is the booking being updated (0 when adding), so it isn't counted against itself.
    private void checkRules(int skipId, String studentId, Route route, LocalDate date) {
        int bookedSeats = 0;
        for (Booking booking : repository.getAll()) {
            if (booking.getId() == skipId || !booking.getTravelDate().equals(date)) {
                continue;
            }
            if (booking.getStudentId().equals(studentId)) {
                throw new IllegalArgumentException("This student already has a booking on that date.");
            }
            if (booking.getRoute() == route) {
                bookedSeats++;
            }
        }
        if (bookedSeats >= route.getSeats()) {
            throw new IllegalArgumentException("The bus on this route is full on that date.");
        }
    }
}
