package citymove.service;

import citymove.model.Schedule;

public class ScheduleService {

    Schedule[] schedules = new Schedule[100];
    int count = 0;

    // Fixed: undo now stores both the index AND old time to correctly restore state
    // Using two parallel arrays as a manual stack (since StackDS only handles int)
    int[] undoIndexStack = new int[100];
    String[] undoTimeStack = new String[100];
    int undoTop = -1;

    public void addSchedule(int id, int busId, String time) {

        Schedule s = new Schedule(id, busId, time);
        schedules[count] = s;
        count++;

        System.out.println("Schedule added successfully: " + s);
    }

    public void displaySchedules() {

        if (count == 0) {
            System.out.println("No schedules available");
            return;
        }

        System.out.println("All Schedules:");
        for (int i = 0; i < count; i++) {
            System.out.println("[" + i + "] " + schedules[i]);
        }
    }

    public void updateSchedule(int index, String newTime) {

        if (index < 0 || index >= count) {
            System.out.println("Invalid schedule index. Valid range: 0 to " + (count - 1));
            return;
        }

        // Fixed: save the OLD time AND the index before overwriting, so undo can restore it
        undoTop++;
        undoIndexStack[undoTop] = index;
        undoTimeStack[undoTop] = schedules[index].getTime();

        schedules[index].setTime(newTime);

        System.out.println("Schedule updated successfully: " + schedules[index]);
    }

    // Fixed: now actually restores the previous time instead of just discarding a value
    public void undoUpdate() {

        if (undoTop == -1) {
            System.out.println("Nothing to undo");
            return;
        }

        int index = undoIndexStack[undoTop];
        String oldTime = undoTimeStack[undoTop];
        undoTop--;

        schedules[index].setTime(oldTime);

        System.out.println("Undo successful. Schedule [" + index + "] restored to time: " + oldTime);
    }

    public void displayUndoStack() {

        if (undoTop == -1) {
            System.out.println("Undo stack is empty");
            return;
        }

        System.out.println("Undo history (most recent first):");
        for (int i = undoTop; i >= 0; i--) {
            System.out.println("  Index " + undoIndexStack[i] + " → old time was: " + undoTimeStack[i]);
        }
    }
}
