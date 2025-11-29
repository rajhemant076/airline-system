import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import java.util.stream.Collectors;

public class BookingServiceImpl implements BookingService {
  private List<Booking> bookings;
  private FlightService flightService;
  private JsonStorageUtil jsonStorage;

  public BookingServiceImpl(FlightService flightService, JsonStorageUtil jsonStorage) {
    this.flightService = flightService;
    this.jsonStorage = jsonStorage;
    loadBookings();
  }

  private void loadBookings() {
    bookings = jsonStorage.loadBookings();
    if (bookings == null) {
      bookings = new ArrayList<>();
    }
  }

  private void saveBookings() {
    jsonStorage.saveBookings(bookings);
  }

  @Override
  public Booking createBooking(Passenger passenger, Flight flight, int numSeats) {
    if (numSeats <= 0) {
      throw new IllegalArgumentException("Number of seats must be positive");
    }

    if (flight.getAvailableSeats() < numSeats) {
      throw new IllegalArgumentException("Not enough available seats");
    }

    // Update flight available seats
    flight.setAvailableSeats(flight.getAvailableSeats() - numSeats);
    flightService.updateFlight(flight);

    // Create booking
    String bookingId = "B" + UUID.randomUUID().toString().substring(0, 8);
    double totalAmount = numSeats * flight.getPrice();

    Booking booking = new Booking(bookingId, passenger.getUserId(), flight.getFlightId(),
        flight.getAirlineId(), numSeats, totalAmount, BookingStatus.CONFIRMED);

    bookings.add(booking);
    saveBookings();
    return booking;
  }

  @Override
  public void cancelBooking(String bookingId) {
    Booking booking = getBookingById(bookingId);
    if (booking == null) {
      throw new IllegalArgumentException("Booking not found with ID: " + bookingId);
    }

    if (booking.getStatus() == BookingStatus.CANCELLED) {
      throw new IllegalArgumentException("Booking is already cancelled");
    }

    // Update flight available seats
    Flight flight = flightService.getFlightById(booking.getFlightId());
    if (flight != null) {
      flight.setAvailableSeats(flight.getAvailableSeats() + booking.getNumSeats());
      flightService.updateFlight(flight);
    }

    // Update booking status
    booking.setStatus(BookingStatus.CANCELLED);
    saveBookings();
  }

  @Override
  public List<Booking> getBookingsByPassenger(String passengerId) {
    return bookings.stream()
        .filter(booking -> booking.getPassengerId().equals(passengerId))
        .collect(Collectors.toList());
  }

  @Override
  public List<Booking> getAllBookings() {
    return new ArrayList<>(bookings);
  }

  @Override
  public Booking getBookingById(String bookingId) {
    return bookings.stream()
        .filter(booking -> booking.getBookingId().equals(bookingId))
        .findFirst()
        .orElse(null);
  }
}