package citymove.model;

public class Incident {

    int incidentID;
    String type;
    int severity;

    public Incident(int incidentID, String type, int severity) {
        this.incidentID = incidentID;
        this.type = type;
        this.severity = severity;
    }

    public int getIncidentID() { return incidentID; }
    public void setIncidentID(int incidentID) { this.incidentID = incidentID; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getSeverity() { return severity; }
    public void setSeverity(int severity) { this.severity = severity; }

    @Override
    public String toString() {
        return "Incident [ID: " + incidentID + ", Type: " + type + ", Severity: " + severity + "]";
    }
}
