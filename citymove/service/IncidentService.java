package citymove.service;

import citymove.datastructures.HeapDS;
import citymove.model.Incident;

public class IncidentService {

    Incident[] incidents = new Incident[100];
    int count = 0;

    HeapDS incidentHeap = new HeapDS();

    public void reportIncident(int id, String type, int severity) {

        Incident inc = new Incident(id, type, severity);

        // Fixed: was inserting the same incident TWICE (duplicate lines removed)
        incidents[count] = inc;
        count++;

        incidentHeap.insert(severity);

        System.out.println("Incident reported successfully: " + inc);
    }

    public void displayIncidents() {
        if (count == 0) {
            System.out.println("No incidents reported");
            return;
        }
        System.out.println("All Incidents:");
        for (int i = 0; i < count; i++) {
            System.out.println(incidents[i]);
        }
    }

    public void handleIncident() {
        if (incidentHeap.size == 0) {
            System.out.println("No incidents to handle");
            return;
        }
        System.out.println("Handling highest priority incident (Severity: " + incidentHeap.heap[0] + ")");
        incidentHeap.delete();
    }

    public void displayHeap() {
        incidentHeap.display();
    }
}
