import java.util.List;

public interface UserService {
  Passenger registerPassenger(String name, String email, String password, String phoneNumber, int age);

  User login(String email, String password);

  List<User> getAllUsers();

  User getUserById(String userId);
}