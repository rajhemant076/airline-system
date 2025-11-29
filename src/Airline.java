public class Airline {
  private String airlineId;
  private String name;
  private AirlineType type;
  private String country;

  public Airline() {
  }

  public Airline(String airlineId, String name, AirlineType type, String country) {
    this.airlineId = airlineId;
    this.name = name;
    this.type = type;
    this.country = country;
  }

  // Getters and Setters
  public String getAirlineId() {
    return airlineId;
  }

  public void setAirlineId(String airlineId) {
    this.airlineId = airlineId;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public AirlineType getType() {
    return type;
  }

  public void setType(AirlineType type) {
    this.type = type;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  @Override
  public String toString() {
    return "Airline{" +
        "airlineId='" + airlineId + '\'' +
        ", name='" + name + '\'' +
        ", type=" + type +
        ", country='" + country + '\'' +
        '}';
  }
}