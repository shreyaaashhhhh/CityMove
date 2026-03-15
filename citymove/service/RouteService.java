package citymove.service;

import citymove.algorithms.Sorting;
import citymove.datastructures.LinkedListDS;
import citymove.model.Route;

public class RouteService {

    Route[] routes = new Route[50];
    int[] distances = new int[50];
    LinkedListDS[] routeStops = new LinkedListDS[50];
    int count = 0;

    public void createRoute(int routeId, String routeName, int distance) {

        Route r = new Route(routeId, routeName, distance);
        routes[count] = r;
        distances[count] = distance;
        routeStops[count] = new LinkedListDS();
        count++;

        System.out.println("Route created successfully: " + r);
    }

    public void addStopToRoute(int routeIndex, int stopID) {

        // Fixed: added check for negative index (was only checking upper bound)
        if (routeIndex < 0 || routeIndex >= count) {
            System.out.println("Invalid route index. Valid range: 0 to " + (count - 1));
            return;
        }

        routeStops[routeIndex].insertEnd(stopID);
        System.out.println("Stop " + stopID + " added to route index " + routeIndex);
    }

    public void displayRoutes() {
        if (count == 0) {
            System.out.println("No routes available");
            return;
        }
        System.out.println("All Routes:");
        for (int i = 0; i < count; i++) {
            System.out.println("[" + i + "] " + routes[i]);
        }
    }

    public void displayStops(int routeIndex) {

        // Fixed: added check for negative index
        if (routeIndex < 0 || routeIndex >= count) {
            System.out.println("Invalid route index. Valid range: 0 to " + (count - 1));
            return;
        }

        System.out.println("Stops in Route [" + routeIndex + "] " + routes[routeIndex].getRouteName() + ":");
        routeStops[routeIndex].display();
    }

    public void sortRoutesByDistance() {

        if (count == 0) {
            System.out.println("No routes available");
            return;
        }

        // Fixed: using overloaded sort that keeps routeStops in sync with routes
        Sorting.bubbleSortRoutes(routes, routeStops, count);

        System.out.println("Routes sorted by distance:");
        for (int i = 0; i < count; i++) {
            System.out.println(routes[i]);
        }
    }
}
