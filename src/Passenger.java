public class Passenger extends User {
  private String phoneNumber;
  private int age;

  public Passenger() {
  }

  public Passenger(String userId, String name, String email, String password,
      String phoneNumber, int age) {
    super(userId, name, email, password);
    this.phoneNumber = phoneNumber;
    this.age = age;
  }

  // Getters and Setters
  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  @Override
  public String toString() {
    return "Passenger{" +
        "userId='" + userId + '\'' +
        ", name='" + name + '\'' +
        ", email='" + email + '\'' +
        ", phoneNumber='" + phoneNumber + '\'' +
        ", age=" + age +
        '}';
  }
}