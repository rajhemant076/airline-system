import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

public class UserServiceImpl implements UserService {
  private List<User> users;
  private JsonStorageUtil jsonStorage;

  public UserServiceImpl(JsonStorageUtil jsonStorage) {
    this.jsonStorage = jsonStorage;
    loadUsers();
    initializeDefaultAdmin();
  }

  private void loadUsers() {
    users = jsonStorage.loadUsers();
    if (users == null) {
      users = new ArrayList<>();
    }
  }

  private void initializeDefaultAdmin() {
    boolean adminExists = users.stream()
        .anyMatch(user -> user instanceof Admin && user.getEmail().equals("admin"));

    if (!adminExists) {
      Admin defaultAdmin = new Admin(
          "admin001",
          "System Administrator",
          "admin",
          "admin123");
      users.add(defaultAdmin);
      saveUsers();
    }
  }

  private void saveUsers() {
    jsonStorage.saveUsers(users);
  }

  @Override
  public Passenger registerPassenger(String name, String email, String password,
      String phoneNumber, int age) {
    // Check if user already exists
    if (users.stream().anyMatch(user -> user.getEmail().equals(email))) {
      throw new IllegalArgumentException("User with this email already exists");
    }

    String userId = "P" + UUID.randomUUID().toString().substring(0, 8);
    Passenger passenger = new Passenger(userId, name, email, password, phoneNumber, age);
    users.add(passenger);
    saveUsers();
    return passenger;
  }

  @Override
  public User login(String email, String password) {
    return users.stream()
        .filter(user -> user.getEmail().equals(email) && user.getPassword().equals(password))
        .findFirst()
        .orElse(null);
  }

  @Override
  public List<User> getAllUsers() {
    return new ArrayList<>(users);
  }

  @Override
  public User getUserById(String userId) {
    return users.stream()
        .filter(user -> user.getUserId().equals(userId))
        .findFirst()
        .orElse(null);
  }
}