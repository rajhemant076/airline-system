import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.List;
import java.util.ArrayList;

public class JsonStorageUtil {
  private static final String USERS_FILE = "users.json";
  private static final String FLIGHTS_FILE = "flights.json";
  private static final String BOOKINGS_FILE = "bookings.json";

  private Gson gson;

  public JsonStorageUtil() {
    this.gson = new GsonBuilder()
        .setPrettyPrinting()
        .create();
  }

  // User operations with custom handling for inheritance
  public void saveUsers(List<User> users) {
    saveToFile(USERS_FILE, users);
  }

  public List<User> loadUsers() {
    File file = new File(USERS_FILE);
    if (!file.exists()) {
      return new ArrayList<>();
    }

    try (FileReader reader = new FileReader(USERS_FILE)) {
      JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();
      List<User> users = new ArrayList<>();

      for (JsonElement element : jsonArray) {
        JsonObject jsonObject = element.getAsJsonObject();
        String userType = jsonObject.has("phoneNumber") ? "passenger" : "admin";

        if ("passenger".equals(userType)) {
          Passenger passenger = gson.fromJson(jsonObject, Passenger.class);
          users.add(passenger);
        } else {
          Admin admin = gson.fromJson(jsonObject, Admin.class);
          users.add(admin);
        }
      }
      return users;
    } catch (IOException e) {
      System.err.println("Error loading users: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  // Flight operations
  public void saveFlights(List<Flight> flights) {
    saveToFile(FLIGHTS_FILE, flights);
  }

  public List<Flight> loadFlights() {
    Type flightListType = new TypeToken<List<Flight>>() {
    }.getType();
    List<Flight> flights = loadFromFile(FLIGHTS_FILE, flightListType);
    return flights != null ? flights : new ArrayList<>();
  }

  // Booking operations
  public void saveBookings(List<Booking> bookings) {
    saveToFile(BOOKINGS_FILE, bookings);
  }

  public List<Booking> loadBookings() {
    Type bookingListType = new TypeToken<List<Booking>>() {
    }.getType();
    List<Booking> bookings = loadFromFile(BOOKINGS_FILE, bookingListType);
    return bookings != null ? bookings : new ArrayList<>();
  }

  // Generic file operations
  private <T> void saveToFile(String filename, T data) {
    try (FileWriter writer = new FileWriter(filename)) {
      gson.toJson(data, writer);
    } catch (IOException e) {
      System.err.println("Error saving to " + filename + ": " + e.getMessage());
    }
  }

  private <T> T loadFromFile(String filename, Type type) {
    File file = new File(filename);
    if (!file.exists()) {
      return null;
    }

    try (FileReader reader = new FileReader(filename)) {
      return gson.fromJson(reader, type);
    } catch (IOException e) {
      System.err.println("Error loading from " + filename + ": " + e.getMessage());
      return null;
    }
  }
}