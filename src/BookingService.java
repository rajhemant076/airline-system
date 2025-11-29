import java.util.List;

public interface BookingService {
  Booking createBooking(Passenger passenger, Flight flight, int numSeats);

  void cancelBooking(String bookingId);

  List<Booking> getBookingsByPassenger(String passengerId);

  List<Booking> getAllBookings();

  Booking getBookingById(String bookingId);
}