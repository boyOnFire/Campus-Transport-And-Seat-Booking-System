import java.time.LocalTime;
import model.Route;
import repository.InMemoryBookingRepository;
import service.BookingService;
import service.BookingValidator;
import ui.BookingForm;

/**
 - Starts the app.
 */
public class Main {

    public static void main(String[] args) {
        Route[] routes = {
            new Route("R1 - University Town", new String[] {"Saddar", "Tehkal", "University Town"}, LocalTime.of(7, 30), 40),
            new Route("R2 - Hayatabad", new String[] {"Phase 3", "Phase 5", "Phase 7"}, LocalTime.of(7, 15), 30),
            // A small van with 3 seats, to show the "bus is full" check
            new Route("R3 - Charsadda Road", new String[] {"Faqirabad", "Gulbahar", "Hashtnagri"}, LocalTime.of(7, 0), 3)
        };

        // Main selects the real storage class. BookingService only knows the interface.
        BookingService service = new BookingService(new InMemoryBookingRepository(), new BookingValidator());
        new BookingForm(service, routes).show();
    }
}
