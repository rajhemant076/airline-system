public class Flight {
  private String flightId;
  private String airlineId;
  private AirlineType type;
  private String source;
  private String destination;
  private String departureDateTime;
  private String arrivalDateTime;
  private int totalSeats;
  private int availableSeats;
  private double price;

  public Flight() {
  }

  public Flight(String flightId, String airlineId, AirlineType type, String source,
      String destination, String departureDateTime, String arrivalDateTime,
      int totalSeats, int availableSeats, double price) {
    this.flightId = flightId;
    this.airlineId = airlineId;
    this.type = type;
    this.source = source;
    this.destination = destination;
    this.departureDateTime = departureDateTime;
    this.arrivalDateTime = arrivalDateTime;
    this.totalSeats = totalSeats;
    this.availableSeats = availableSeats;
    this.price = price;
  }

  // Getters and Setters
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

  public AirlineType getType() {
    return type;
  }

  public void setType(AirlineType type) {
    this.type = type;
  }

  public String getSource() {
    return source;
  }

  public void setSource(String source) {
    this.source = source;
  }

  public String getDestination() {
    return destination;
  }

  public void setDestination(String destination) {
    this.destination = destination;
  }

  public String getDepartureDateTime() {
    return departureDateTime;
  }

  public void setDepartureDateTime(String departureDateTime) {
    this.departureDateTime = departureDateTime;
  }

  public String getArrivalDateTime() {
    return arrivalDateTime;
  }

  public void setArrivalDateTime(String arrivalDateTime) {
    this.arrivalDateTime = arrivalDateTime;
  }

  public int getTotalSeats() {
    return totalSeats;
  }

  public void setTotalSeats(int totalSeats) {
    this.totalSeats = totalSeats;
  }

  public int getAvailableSeats() {
    return availableSeats;
  }

  public void setAvailableSeats(int availableSeats) {
    this.availableSeats = availableSeats;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  @Override
  public String toString() {
    return String.format(
        "Flight ID: %-8s | Airline: %-12s | Route: %-15s to %-15s\n" +
            "Departure: %-16s | Arrival: %-16s | Seats: %d/%d | Price: $%.2f",
        flightId, airlineId, source, destination,
        departureDateTime, arrivalDateTime, availableSeats, totalSeats, price);
  }
}