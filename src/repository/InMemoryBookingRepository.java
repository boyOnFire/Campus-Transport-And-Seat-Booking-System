package repository;

import java.util.ArrayList;
import java.util.List;
import model.Booking;

/**
  - Keeps bookings in an ArrayList while the app is running.
 */
public class InMemoryBookingRepository implements BookingRepository {

    private ArrayList<Booking> bookings = new ArrayList<>();

    @Override
    public void add(Booking booking) {
        bookings.add(booking);
    }

    @Override
    public List<Booking> getAll() {
        return bookings;
    }

    // Returns null if there is no booking with this ID.
    @Override
    public Booking findById(int id) {
        for (Booking booking : bookings) {
            if (booking.getId() == id) {
                return booking;
            }
        }
        return null;
    }

    @Override
    public void update(Booking booking) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getId() == booking.getId()) {
                bookings.set(i, booking);
            }
        }
    }

    @Override
    public void delete(int id) {
        bookings.remove(findById(id));
    }
}
