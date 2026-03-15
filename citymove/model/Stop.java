package citymove.model;

public class Stop {

    int stopID;
    String stopName;
    String location;

    public Stop(int stopID, String stopName, String location) {
        this.stopID = stopID;
        this.stopName = stopName;
        this.location = location;
    }

    public int getStopID() { return stopID; }
    public void setStopID(int stopID) { this.stopID = stopID; }

    public String getStopName() { return stopName; }
    public void setStopName(String stopName) { this.stopName = stopName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String toString() {
        return "Stop [ID: " + stopID + ", Name: " + stopName + ", Location: " + location + "]";
    }
}
