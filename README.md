# Campus Transport and Seat Booking System

A Java Swing app where students book a seat on a university bus route.
Made for Software Design and Analysis, Assignment 5.

## Features
- Add, view, update and delete seat bookings
- Choose a route and a stop, and enter the travel date
- Input checks: student ID format (e.g. 25P-1234), name, real dates only (2027-02-45 is rejected), no past dates
- Booking rules: a bus can't be overbooked, one booking per student per day, and a booking can only be changed or cancelled up to 2 hours before the bus leaves

## How to run
Needs Java (tested with Java 21).

**VS Code:** open this folder, open `src/Main.java` and click **Run**.

**Terminal:**
```
javac -d bin -sourcepath src src/Main.java
java -cp bin Main
```

## Project structure
```
src/
  Main.java          starts the app
  model/             Route, Booking
  repository/        BookingRepository (interface), InMemoryBookingRepository
  service/           BookingService (add, view, update, delete + rules), BookingValidator (input checks)
  ui/                BookingForm (the window)
```

## Design principles
- **Single Responsibility:** the screen, the booking rules, the input checks and the storage are each in their own class.
- **Dependency Inversion:** `BookingService` only uses the `BookingRepository` interface. `Main` chooses `InMemoryBookingRepository`.

Bookings are kept in memory, so they are cleared when the app closes.
