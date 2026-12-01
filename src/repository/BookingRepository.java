package repository;

import java.util.List;
import model.Booking;

/**
 * Stores bookings.
 * BookingService uses this interface instead of a real class (Dependency Inversion),
 * so the storage could change to a file or database without changing BookingService.
 */
public interface BookingRepository {

    void add(Booking booking);

    List<Booking> getAll();

    Booking findById(int id);

    void update(Booking booking);

    void delete(int id);
}
