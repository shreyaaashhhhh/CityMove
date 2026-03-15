package citymove.main;

import java.util.Scanner;

import citymove.service.PassengerService;
import citymove.service.RouteService;
import citymove.service.IncidentService;
import citymove.service.ScheduleService;

public class CityMoveApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        PassengerService ps = new PassengerService();
        RouteService rs = new RouteService();
        IncidentService is = new IncidentService();
        ScheduleService ss = new ScheduleService();

        int choice;

        System.out.println("========================================");
        System.out.println("     Welcome to CityMove Transport      ");
        System.out.println("========================================");

        while (true) {

            showMenu();

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Passenger ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Passenger Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Pass Type: ");
                    String ptype = sc.nextLine();

                    ps.addPassenger(pid, pname, ptype);
                    break;

                case 2:
                    ps.displayPassengers();
                    break;

                case 3:
                    System.out.print("Enter Passenger ID to add to queue: ");
                    int qid = sc.nextInt();
                    ps.addToQueue(qid);
                    break;

                case 4:
                    ps.boardPassenger();
                    break;

                case 5:
                    System.out.print("Enter Route ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Route Name: ");
                    String rname = sc.nextLine();

                    System.out.print("Enter Distance (km): ");
                    int dist = sc.nextInt();

                    rs.createRoute(rid, rname, dist);
                    break;

                case 6:
                    System.out.print("Enter Route Index: ");
                    int rindex = sc.nextInt();

                    System.out.print("Enter Stop ID: ");
                    int stopid = sc.nextInt();

                    rs.addStopToRoute(rindex, stopid);
                    break;

                case 7:
                    rs.displayRoutes();
                    break;

                case 8:
                    System.out.print("Enter Route Index: ");
                    int idx = sc.nextInt();
                    rs.displayStops(idx);
                    break;

                case 9:
                    System.out.print("Enter Incident ID: ");
                    int iid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Incident Type: ");
                    String type = sc.nextLine();

                    System.out.print("Enter Severity (1-10): ");
                    int sev = sc.nextInt();

                    is.reportIncident(iid, type, sev);
                    break;

                case 10:
                    is.handleIncident();
                    break;

                // Fixed: added missing menu option to display all incidents
                case 11:
                    is.displayIncidents();
                    break;

                case 12:
                    System.out.print("Enter Schedule ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Enter Bus ID: ");
                    int bid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Time (e.g. 08:30 AM): ");
                    String time = sc.nextLine();

                    ss.addSchedule(sid, bid, time);
                    break;

                // Fixed: added missing menu option to display all schedules
                case 13:
                    ss.displaySchedules();
                    break;

                case 14:
                    System.out.print("Enter Schedule Index: ");
                    int sindex = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Time: ");
                    String newtime = sc.nextLine();

                    ss.updateSchedule(sindex, newtime);
                    break;

                case 15:
                    ss.undoUpdate();
                    break;

                case 16:
                    System.out.print("Enter Passenger ID to search: ");
                    int searchId = sc.nextInt();
                    ps.searchPassenger(searchId);
                    break;

                case 17:
                    rs.sortRoutesByDistance();
                    break;

                case 0:
                    System.out.println("Exiting CityMove System. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Menu UI
    public static void showMenu() {

        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║          CITYMOVE TRANSPORT SYSTEM           ║");
        System.out.println("╠══════════════════════════════════════════════╣");

        System.out.println("║ PASSENGER MANAGEMENT                         ║");
        System.out.println("║  1  → Add Passenger                          ║");
        System.out.println("║  2  → Display All Passengers                 ║");
        System.out.println("║  3  → Add Passenger to Boarding Queue        ║");
        System.out.println("║  4  → Board Passenger (Dequeue)              ║");

        System.out.println("╠══════════════════════════════════════════════╣");

        System.out.println("║ ROUTE MANAGEMENT                             ║");
        System.out.println("║  5  → Create Route                           ║");
        System.out.println("║  6  → Add Stop to Route                      ║");
        System.out.println("║  7  → Display All Routes                     ║");
        System.out.println("║  8  → Display Stops of a Route               ║");

        System.out.println("╠══════════════════════════════════════════════╣");

        System.out.println("║ INCIDENT MANAGEMENT                          ║");
        System.out.println("║  9  → Report Incident                        ║");
        System.out.println("║ 10  → Handle Highest Priority Incident       ║");
        System.out.println("║ 11  → Display All Incidents                  ║");

        System.out.println("╠══════════════════════════════════════════════╣");

        System.out.println("║ SCHEDULE MANAGEMENT                          ║");
        System.out.println("║ 12  → Add Schedule                           ║");
        System.out.println("║ 13  → Display All Schedules                  ║");
        System.out.println("║ 14  → Update Schedule Time                   ║");
        System.out.println("║ 15  → Undo Last Schedule Update              ║");

        System.out.println("╠══════════════════════════════════════════════╣");

        System.out.println("║ ALGORITHMS                                   ║");
        System.out.println("║ 16  → Search Passenger by ID                 ║");
        System.out.println("║ 17  → Sort Routes by Distance                ║");

        System.out.println("╠══════════════════════════════════════════════╣");

        System.out.println("║  0  → Exit                                   ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        System.out.print("\nEnter your choice → ");
    }
}
