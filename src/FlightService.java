import java.util.List;

public interface FlightService {
  List<Flight> getAllFlights();

  List<Flight> getFlightsByTypeAndAirline(AirlineType type, String airlineName);

  List<Flight> searchFlights(String source, String destination, String date);

  void addFlight(Flight flight);

  void updateFlight(Flight flight);

  void deleteFlight(String flightId);

  Flight getFlightById(String flightId);
}