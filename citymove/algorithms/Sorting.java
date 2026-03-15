package citymove.algorithms;

import citymove.model.Route;
import citymove.datastructures.LinkedListDS;

public class Sorting {

    // BUBBLE SORT ROUTES BY DISTANCE
    // Fixed: also sorts the parallel routeStops array to keep data consistent
    public static void bubbleSortRoutes(Route[] routes, int size) {

        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (routes[j].getDistance() > routes[j + 1].getDistance()) {
                    Route temp = routes[j];
                    routes[j] = routes[j + 1];
                    routes[j + 1] = temp;
                }
            }
        }
    }

    // OVERLOADED: sorts routes AND keeps routeStops array in sync
    public static void bubbleSortRoutes(Route[] routes, LinkedListDS[] routeStops, int size) {

        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (routes[j].getDistance() > routes[j + 1].getDistance()) {

                    // Swap routes
                    Route tempRoute = routes[j];
                    routes[j] = routes[j + 1];
                    routes[j + 1] = tempRoute;

                    // Swap corresponding stops to stay in sync
                    LinkedListDS tempStops = routeStops[j];
                    routeStops[j] = routeStops[j + 1];
                    routeStops[j + 1] = tempStops;
                }
            }
        }
    }
}
