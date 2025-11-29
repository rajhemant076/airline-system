
import java.util.List;
import java.util.Scanner;

public class Main {
  private static Scanner scanner = new Scanner(System.in);
  private static JsonStorageUtil jsonStorage;
  private static UserService userService;
  private static FlightService flightService;
  private static BookingService bookingService;
  private static Passenger currentPassenger;

  public static void main(String[] args) {
    initializeServices();
    showMainMenu();
  }

  private static void initializeServices() {
    jsonStorage = new JsonStorageUtil();
    userService = new UserServiceImpl(jsonStorage);
    flightService = new FlightServiceImpl(jsonStorage);
    bookingService = new BookingServiceImpl(flightService, jsonStorage);
  }

  private static void showMainMenu() {
    while (true) {
      System.out.println("\n===== AIRLINE MANAGEMENT & BOOKING SYSTEM =====");
      System.out.println("1. Select Airline Type");
      System.out.println("2. Admin Login");
      System.out.println("3. Exit");
      System.out.print("Enter your choice: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          selectAirlineType();
          break;
        case 2:
          adminLogin();
          break;
        case 3:
          System.out.println("Thank you for using Airline System. Goodbye!");
          return;
        default:
          System.out.println("Invalid choice. Please try again.");
      }
    }
  }

  private static void selectAirlineType() {
    System.out.println("\n===== SELECT AIRLINE TYPE =====");
    System.out.println("1. Domestic Airlines");
    System.out.println("2. International Airlines");
    System.out.println("3. Back to Main Menu");
    System.out.print("Enter your choice: ");

    int choice = getIntInput();
    AirlineType type = null;

    switch (choice) {
      case 1:
        type = AirlineType.DOMESTIC;
        break;
      case 2:
        type = AirlineType.INTERNATIONAL;
        break;
      case 3:
        return;
      default:
        System.out.println("Invalid choice.");
        return;
    }

    showAirlineSelection(type);
  }

  private static void showAirlineSelection(AirlineType type) {
    FlightServiceImpl flightServiceImpl = (FlightServiceImpl) flightService;
    List<Airline> airlines = flightServiceImpl.getAirlinesByType(type);

    System.out.println("\n===== SELECT AIRLINE =====");
    for (int i = 0; i < airlines.size(); i++) {
      System.out.println((i + 1) + ". " + airlines.get(i).getName());
    }
    System.out.println((airlines.size() + 1) + ". Back");

    System.out.print("Enter your choice: ");
    int choice = getIntInput();

    if (choice > 0 && choice <= airlines.size()) {
      String selectedAirline = airlines.get(choice - 1).getName();
      showPassengerMenu(type, selectedAirline);
    }
  }

  private static void showPassengerMenu(AirlineType type, String airlineName) {
    while (true) {
      System.out.println("\n===== " + airlineName.toUpperCase() + " - PASSENGER MENU =====");
      System.out.println("1. View Available Flights");
      System.out.println("2. Search Flights");
      System.out.println("3. Book a Ticket");
      System.out.println("4. Cancel a Booking");
      System.out.println("5. View My Bookings");
      System.out.println("6. Login/Register");
      System.out.println("7. Back to Main Menu");
      System.out.print("Enter your choice: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          viewAvailableFlights(type, airlineName);
          break;
        case 2:
          searchFlights();
          break;
        case 3:
          bookTicket(type, airlineName);
          break;
        case 4:
          cancelBooking();
          break;
        case 5:
          viewMyBookings();
          break;
        case 6:
          passengerLoginRegister();
          break;
        case 7:
          return;
        default:
          System.out.println("Invalid choice.");
      }
    }
  }

  private static void viewAvailableFlights(AirlineType type, String airlineName) {
    System.out.println("\n===== AVAILABLE FLIGHTS =====");
    List<Flight> flights = flightService.getFlightsByTypeAndAirline(type, airlineName);

    if (flights.isEmpty()) {
      System.out.println("No flights available for " + airlineName);
    } else {
      for (Flight flight : flights) {
        System.out.println(flight);
        System.out.println("----------------------------------------");
      }
    }
  }

  private static void searchFlights() {
    System.out.println("\n===== SEARCH FLIGHTS =====");
    System.out.print("Enter source: ");
    String source = scanner.nextLine();
    System.out.print("Enter destination: ");
    String destination = scanner.nextLine();
    System.out.print("Enter date (YYYY-MM-DD): ");
    String date = scanner.nextLine();

    List<Flight> flights = flightService.searchFlights(source, destination, date);

    if (flights.isEmpty()) {
      System.out.println("No flights found for the given criteria.");
    } else {
      System.out.println("\n===== SEARCH RESULTS =====");
      for (Flight flight : flights) {
        System.out.println(flight);
        System.out.println("----------------------------------------");
      }
    }
  }

  private static void bookTicket(AirlineType type, String airlineName) {
    if (currentPassenger == null) {
      System.out.println("Please login or register first.");
      return;
    }

    System.out.println("\n===== BOOK A TICKET =====");
    viewAvailableFlights(type, airlineName);

    System.out.print("Enter Flight ID: ");
    String flightId = scanner.nextLine();

    Flight flight = flightService.getFlightById(flightId);
    if (flight == null) {
      System.out.println("Flight not found.");
      return;
    }

    System.out.print("Enter number of seats: ");
    int numSeats = getIntInput();

    try {
      Booking booking = bookingService.createBooking(currentPassenger, flight, numSeats);
      System.out.println("\n===== BOOKING CONFIRMED =====");
      System.out.println("Booking ID: " + booking.getBookingId());
      System.out.println(
          "Flight: " + flight.getFlightId() + " (" + flight.getSource() + " to " + flight.getDestination() + ")");
      System.out.println("Passenger: " + currentPassenger.getName());
      System.out.println("Seats: " + numSeats);
      System.out.println("Total Amount: $" + booking.getTotalAmount());
      System.out.println("Status: " + booking.getStatus());
    } catch (Exception e) {
      System.out.println("Booking failed: " + e.getMessage());
    }
  }

  private static void cancelBooking() {
    if (currentPassenger == null) {
      System.out.println("Please login first.");
      return;
    }

    System.out.println("\n===== CANCEL BOOKING =====");
    viewMyBookings();

    System.out.print("Enter Booking ID to cancel: ");
    String bookingId = scanner.nextLine();

    try {
      bookingService.cancelBooking(bookingId);
      System.out.println("Booking cancelled successfully.");
    } catch (Exception e) {
      System.out.println("Cancellation failed: " + e.getMessage());
    }
  }

  private static void viewMyBookings() {
    if (currentPassenger == null) {
      System.out.println("Please login first.");
      return;
    }

    System.out.println("\n===== MY BOOKINGS =====");
    List<Booking> bookings = bookingService.getBookingsByPassenger(currentPassenger.getUserId());

    if (bookings.isEmpty()) {
      System.out.println("No bookings found.");
    } else {
      for (Booking booking : bookings) {
        System.out.println(booking);
        System.out.println("----------------------------------------");
      }
    }
  }

  private static void passengerLoginRegister() {
    System.out.println("\n===== PASSENGER LOGIN/REGISTER =====");
    System.out.println("1. Login");
    System.out.println("2. Register");
    System.out.println("3. Back");
    System.out.print("Enter your choice: ");

    int choice = getIntInput();
    switch (choice) {
      case 1:
        passengerLogin();
        break;
      case 2:
        passengerRegister();
        break;
      case 3:
        return;
      default:
        System.out.println("Invalid choice.");
    }
  }

  private static void passengerLogin() {
    System.out.print("Email: ");
    String email = scanner.nextLine();
    System.out.print("Password: ");
    String password = scanner.nextLine();

    User user = userService.login(email, password);
    if (user instanceof Passenger) {
      currentPassenger = (Passenger) user;
      System.out.println("Login successful! Welcome " + currentPassenger.getName());
    } else {
      System.out.println("Invalid email or password.");
    }
  }

  private static void passengerRegister() {
    System.out.println("\n===== PASSENGER REGISTRATION =====");
    System.out.print("Name: ");
    String name = scanner.nextLine();
    System.out.print("Email: ");
    String email = scanner.nextLine();
    System.out.print("Password: ");
    String password = scanner.nextLine();
    System.out.print("Phone Number: ");
    String phone = scanner.nextLine();
    System.out.print("Age: ");
    int age = getIntInput();

    try {
      Passenger passenger = userService.registerPassenger(name, email, password, phone, age);
      currentPassenger = passenger;
      System.out.println("Registration successful! Welcome " + passenger.getName());
    } catch (Exception e) {
      System.out.println("Registration failed: " + e.getMessage());
    }
  }

  private static void adminLogin() {
    System.out.println("\n===== ADMIN LOGIN =====");
    System.out.print("Username: ");
    String username = scanner.nextLine();
    System.out.print("Password: ");
    String password = scanner.nextLine();

    User user = userService.login(username, password);
    if (user instanceof Admin) {
      showAdminMenu();
    } else {
      System.out.println("Invalid admin credentials.");
    }
  }

  private static void showAdminMenu() {
    while (true) {
      System.out.println("\n===== ADMIN MENU =====");
      System.out.println("1. Add Flight");
      System.out.println("2. Update Flight");
      System.out.println("3. Delete Flight");
      System.out.println("4. View All Flights");
      System.out.println("5. View All Bookings");
      System.out.println("6. Save Data to JSON");
      System.out.println("7. Load Data from JSON");
      System.out.println("8. Logout");
      System.out.print("Enter your choice: ");

      int choice = getIntInput();
      switch (choice) {
        case 1:
          addFlight();
          break;
        case 2:
          updateFlight();
          break;
        case 3:
          deleteFlight();
          break;
        case 4:
          viewAllFlights();
          break;
        case 5:
          viewAllBookings();
          break;
        case 6:
          saveDataToJson();
          break;
        case 7:
          loadDataFromJson();
          break;
        case 8:
          return;
        default:
          System.out.println("Invalid choice.");
      }
    }
  }

  private static void addFlight() {
    System.out.println("\n===== ADD FLIGHT =====");

    System.out.print("Flight ID: ");
    String flightId = scanner.nextLine();

    System.out.print("Airline ID: ");
    String airlineId = scanner.nextLine();

    System.out.println("Flight Type (1. DOMESTIC, 2. INTERNATIONAL): ");
    int typeChoice = getIntInput();
    AirlineType type = (typeChoice == 1) ? AirlineType.DOMESTIC : AirlineType.INTERNATIONAL;

    System.out.print("Source: ");
    String source = scanner.nextLine();

    System.out.print("Destination: ");
    String destination = scanner.nextLine();

    System.out.print("Departure Date Time (YYYY-MM-DD HH:mm): ");
    String departure = scanner.nextLine();

    System.out.print("Arrival Date Time (YYYY-MM-DD HH:mm): ");
    String arrival = scanner.nextLine();

    System.out.print("Total Seats: ");
    int totalSeats = getIntInput();

    System.out.print("Price: ");
    double price = getDoubleInput();

    Flight flight = new Flight(flightId, airlineId, type, source, destination,
        departure, arrival, totalSeats, totalSeats, price);

    flightService.addFlight(flight);
    System.out.println("Flight added successfully.");
  }

  private static void updateFlight() {
    System.out.println("\n===== UPDATE FLIGHT =====");
    viewAllFlights();

    System.out.print("Enter Flight ID to update: ");
    String flightId = scanner.nextLine();

    Flight flight = flightService.getFlightById(flightId);
    if (flight == null) {
      System.out.println("Flight not found.");
      return;
    }

    System.out.println("Current flight details:");
    System.out.println(flight);

    // Simplified update - in real scenario, you'd update individual fields
    System.out.print("New price: ");
    double newPrice = getDoubleInput();
    flight.setPrice(newPrice);

    flightService.updateFlight(flight);
    System.out.println("Flight updated successfully.");
  }

  private static void deleteFlight() {
    System.out.println("\n===== DELETE FLIGHT =====");
    viewAllFlights();

    System.out.print("Enter Flight ID to delete: ");
    String flightId = scanner.nextLine();

    try {
      flightService.deleteFlight(flightId);
      System.out.println("Flight deleted successfully.");
    } catch (Exception e) {
      System.out.println("Deletion failed: " + e.getMessage());
    }
  }

  private static void viewAllFlights() {
    System.out.println("\n===== ALL FLIGHTS =====");
    List<Flight> flights = flightService.getAllFlights();

    if (flights.isEmpty()) {
      System.out.println("No flights available.");
    } else {
      for (Flight flight : flights) {
        System.out.println(flight);
        System.out.println("----------------------------------------");
      }
    }
  }

  private static void viewAllBookings() {
    System.out.println("\n===== ALL BOOKINGS =====");
    List<Booking> bookings = bookingService.getAllBookings();

    if (bookings.isEmpty()) {
      System.out.println("No bookings available.");
    } else {
      for (Booking booking : bookings) {
        System.out.println(booking);
        System.out.println("----------------------------------------");
      }
    }
  }

  private static void saveDataToJson() {
    // Data is automatically saved after each operation
    System.out.println("Data is automatically saved to JSON files after each operation.");
  }

  private static void loadDataFromJson() {
    // Data is automatically loaded on startup
    System.out.println("Data is automatically loaded from JSON files on startup.");
  }

  // Utility methods for input validation
  private static int getIntInput() {
    while (true) {
      try {
        return Integer.parseInt(scanner.nextLine());
      } catch (NumberFormatException e) {
        System.out.print("Invalid input. Please enter a number: ");
      }
    }
  }

  private static double getDoubleInput() {
    while (true) {
      try {
        return Double.parseDouble(scanner.nextLine());
      } catch (NumberFormatException e) {
        System.out.print("Invalid input. Please enter a decimal number: ");
      }
    }
  }
}