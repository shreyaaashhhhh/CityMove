package citymove.model;

public class Schedule {

    int scheduleId;
    int busId;
    String time;

    public Schedule(int scheduleId, int busId, String time) {
        this.scheduleId = scheduleId;
        this.busId = busId;
        this.time = time;
    }

    public int getScheduleId() { return scheduleId; }
    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }

    public int getBusId() { return busId; }
    public void setBusId(int busId) { this.busId = busId; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    @Override
    public String toString() {
        return "Schedule [ID: " + scheduleId + ", Bus ID: " + busId + ", Time: " + time + "]";
    }
}
