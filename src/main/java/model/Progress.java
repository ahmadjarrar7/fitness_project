package model;

import enumrations.Attendance;
import enumrations.CompletionRate;

public class Progress {
    private Attendance attendance;
    private CompletionRate completionRate;
    public Attendance getAttendance() {
        return attendance;
    }
    public void setAttendance(Attendance attendance) {
        this.attendance = attendance;
    }
    public CompletionRate getCompletionRate() {
        return completionRate;
    }
    public void setCompletionRate(CompletionRate completionRate) {
        this.completionRate = completionRate;
    }
    @Override
    public String toString() {
        return "Attendance: " + attendance + "\nCompletion Rate: " + completionRate;
    }
}
