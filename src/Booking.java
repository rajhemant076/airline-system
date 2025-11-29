import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
  private String bookingId;
  private String passengerId;
  private String flightId;
  private String airlineId;
  private String bookingDateTime;
  private int numSeats;
  private double totalAmount;
  private BookingStatus status;

  public Booking() {
  }

  public Booking(String bookingId, String passengerId, String flightId, String airlineId,
      int numSeats, double totalAmount, BookingStatus status) {
    this.bookingId = bookingId;
    this.passengerId = passengerId;
    this.flightId = flightId;
    this.airlineId = airlineId;
    this.bookingDateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    this.numSeats = numSeats;
    this.totalAmount = totalAmount;
    this.status = status;
  }

  // Getters and Setters
  public String getBookingId() {
    return bookingId;
  }

  public void setBookingId(String bookingId) {
    this.bookingId = bookingId;
  }

  public String getPassengerId() {
    return passengerId;
  }

  public void setPassengerId(String passengerId) {
    this.passengerId = passengerId;
  }

  public String getFlightId() {
    return flightId;
  }

  public void setFlightId(String flightId) {
    this.flightId = flightId;
  }

  public String getAirlineId() {
    return airlineId;
  }

  public void setAirlineId(String airlineId) {
    this.airlineId = airlineId;
  }

  public String getBookingDateTime() {
    return bookingDateTime;
  }

  public void setBookingDateTime(String bookingDateTime) {
    this.bookingDateTime = bookingDateTime;
  }

  public int getNumSeats() {
    return numSeats;
  }

  public void setNumSeats(int numSeats) {
    this.numSeats = numSeats;
  }

  public double getTotalAmount() {
    return totalAmount;
  }

  public void setTotalAmount(double totalAmount) {
    this.totalAmount = totalAmount;
  }

  public BookingStatus getStatus() {
    return status;
  }

  public void setStatus(BookingStatus status) {
    this.status = status;
  }

  @Override
  public String toString() {
    return String.format(
        "Booking ID: %-8s | Passenger: %-8s | Flight: %-8s\n" +
            "Airline: %-12s | Seats: %-2d | Amount: $%-8.2f | Status: %-10s | Date: %s",
        bookingId, passengerId, flightId, airlineId, numSeats, totalAmount, status, bookingDateTime);
  }
}