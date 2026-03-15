package citymove.model;

public class Passenger {

    int passengerId;
    String name;
    String passType;

    public Passenger(int passengerId, String name, String passType) {
        this.passengerId = passengerId;
        this.name = name;
        this.passType = passType;
    }

    public int getPassengerId() { return passengerId; }
    public void setPassengerId(int passengerId) { this.passengerId = passengerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassType() { return passType; }
    public void setPassType(String passType) { this.passType = passType; }

    @Override
    public String toString() {
        return "Passenger [ID: " + passengerId + ", Name: " + name + ", Pass Type: " + passType + "]";
    }
}
