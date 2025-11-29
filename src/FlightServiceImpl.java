import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class FlightServiceImpl implements FlightService {
  private List<Flight> flights;
  private List<Airline> airlines;
  private JsonStorageUtil jsonStorage;

  public FlightServiceImpl(JsonStorageUtil jsonStorage) {
    this.jsonStorage = jsonStorage;
    loadFlights();
    initializeAirlines();
    initializeSampleFlights();
  }

  private void loadFlights() {
    flights = jsonStorage.loadFlights();
    if (flights == null) {
      flights = new ArrayList<>();
    }
  }

  private void initializeAirlines() {
    airlines = new ArrayList<>();
    // Domestic airlines
    airlines.add(new Airline("AI01", "Indigo", AirlineType.DOMESTIC, "India"));
    airlines.add(new Airline("AI02", "Air India", AirlineType.DOMESTIC, "India"));
    airlines.add(new Airline("AI03", "SpiceJet", AirlineType.DOMESTIC, "India"));

    // International airlines
    airlines.add(new Airline("AI04", "Emirates", AirlineType.INTERNATIONAL, "UAE"));
    airlines.add(new Airline("AI05", "Qatar Airways", AirlineType.INTERNATIONAL, "Qatar"));
    airlines.add(new Airline("AI06", "Singapore Airlines", AirlineType.INTERNATIONAL, "Singapore"));
  }

  private void initializeSampleFlights() {
    if (flights.isEmpty()) {
      // Sample domestic flights
      flights.add(new Flight("F101", "AI01", AirlineType.DOMESTIC, "Delhi", "Mumbai",
          "2024-02-15 08:00", "2024-02-15 10:00", 180, 180, 4500.0));
      flights.add(new Flight("F102", "AI02", AirlineType.DOMESTIC, "Mumbai", "Chennai",
          "2024-02-15 14:00", "2024-02-15 16:30", 200, 200, 5200.0));

      // Sample international flights
      flights.add(new Flight("F201", "AI04", AirlineType.INTERNATIONAL, "Delhi", "Dubai",
          "2024-02-15 22:00", "2024-02-16 01:00", 300, 300, 25000.0));
      flights.add(new Flight("F202", "AI05", AirlineType.INTERNATIONAL, "Mumbai", "Doha",
          "2024-02-16 02:00", "2024-02-16 04:30", 280, 280, 28000.0));

      saveFlights();
    }
  }

  private void saveFlights() {
    jsonStorage.saveFlights(flights);
  }

  @Override
  public List<Flight> getAllFlights() {
    return new ArrayList<>(flights);
  }

  @Override
  public List<Flight> getFlightsByTypeAndAirline(AirlineType type, String airlineName) {
    Airline airline = airlines.stream()
        .filter(a -> a.getName().equalsIgnoreCase(airlineName) && a.getType() == type)
        .findFirst()
        .orElse(null);

    if (airline == null) {
      return new ArrayList<>();
    }

    return flights.stream()
        .filter(flight -> flight.getAirlineId().equals(airline.getAirlineId()) && flight.getType() == type)
        .collect(Collectors.toList());
  }

  @Override
  public List<Flight> searchFlights(String source, String destination, String date) {
    return flights.stream()
        .filter(flight -> flight.getSource().equalsIgnoreCase(source) &&
            flight.getDestination().equalsIgnoreCase(destination) &&
            flight.getDepartureDateTime().startsWith(date))
        .collect(Collectors.toList());
  }

  @Override
  public void addFlight(Flight flight) {
    flights.add(flight);
    saveFlights();
  }

  @Override
  public void updateFlight(Flight updatedFlight) {
    for (int i = 0; i < flights.size(); i++) {
      if (flights.get(i).getFlightId().equals(updatedFlight.getFlightId())) {
        flights.set(i, updatedFlight);
        saveFlights();
        return;
      }
    }
    throw new IllegalArgumentException("Flight not found with ID: " + updatedFlight.getFlightId());
  }

  @Override
  public void deleteFlight(String flightId) {
    boolean removed = flights.removeIf(flight -> flight.getFlightId().equals(flightId));
    if (removed) {
      saveFlights();
    } else {
      throw new IllegalArgumentException("Flight not found with ID: " + flightId);
    }
  }

  @Override
  public Flight getFlightById(String flightId) {
    return flights.stream()
        .filter(flight -> flight.getFlightId().equals(flightId))
        .findFirst()
        .orElse(null);
  }

  public List<Airline> getAirlinesByType(AirlineType type) {
    return airlines.stream()
        .filter(airline -> airline.getType() == type)
        .collect(Collectors.toList());
  }

  public Airline getAirlineByName(String airlineName) {
    return airlines.stream()
        .filter(airline -> airline.getName().equalsIgnoreCase(airlineName))
        .findFirst()
        .orElse(null);
  }
}