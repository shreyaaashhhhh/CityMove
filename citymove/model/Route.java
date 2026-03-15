package citymove.model;

public class Route {

    int routeID;
    String routeName;
    int distance;

    public Route(int routeID, String routeName, int distance) {
        this.routeID = routeID;
        this.routeName = routeName;
        this.distance = distance;
    }

    public int getRouteID() { return routeID; }
    public void setRouteID(int routeID) { this.routeID = routeID; }

    // Fixed: was getRoutName() — typo corrected to getRouteName()
    public String getRouteName() { return routeName; }
    public void setRouteName(String routeName) { this.routeName = routeName; }

    public int getDistance() { return distance; }
    public void setDistance(int distance) { this.distance = distance; }

    @Override
    public String toString() {
        return "Route [ID: " + routeID + ", Name: " + routeName + ", Distance: " + distance + " km]";
    }
}
