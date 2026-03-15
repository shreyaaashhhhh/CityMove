package citymove.service;

import citymove.algorithms.Searching;
import citymove.datastructures.QueueDS;
import citymove.model.Passenger;

public class PassengerService {

    Passenger[] passengers = new Passenger[100];
    int[] passengerIds = new int[100];
    int count = 0;

    QueueDS boardingQueue = new QueueDS();

    public void addPassenger(int id, String name, String passType) {

        Passenger p = new Passenger(id, name, passType);
        passengers[count] = p;
        passengerIds[count] = id;
        count++;

        System.out.println("Passenger added successfully: " + p);
    }

    public void displayPassengers() {
        if (count == 0) {
            System.out.println("No passengers available");
            return;
        }
        System.out.println("All Passengers:");
        for (int i = 0; i < count; i++) {
            System.out.println(passengers[i]);
        }
    }

    public void addToQueue(int passengerId) {
        boardingQueue.enqueue(passengerId);
        System.out.println("Passenger " + passengerId + " added to boarding queue");
    }

    public void boardPassenger() {
        System.out.print("Boarding: ");
        boardingQueue.dequeue();
    }

    public void displayQueue() {
        boardingQueue.display();
    }

    public void searchPassenger(int id) {
        int index = Searching.linearSearch(passengerIds, count, id);

        if (index == -1) {
            System.out.println("Passenger with ID " + id + " not found");
        } else {
            System.out.println("Passenger found:");
            System.out.println(passengers[index]);
        }
    }
}
