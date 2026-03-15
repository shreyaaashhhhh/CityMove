package citymove.model;

public class Bus {

    int busID;
    int capacity;
    String routeCode;

    public Bus(int busID, int capacity, String routeCode) {
        this.busID = busID;
        this.capacity = capacity;
        this.routeCode = routeCode;
    }

    public int getBusID() { return busID; }
    public void setBusID(int busID) { this.busID = busID; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getRouteCode() { return routeCode; }
    public void setRouteCode(String routeCode) { this.routeCode = routeCode; }

    @Override
    public String toString() {
        return "Bus [ID: " + busID + ", Capacity: " + capacity + ", Route Code: " + routeCode + "]";
    }
}
