package MainClasses;

public enum Attendance {
    EXCELLENT("Excellent", "Client attended all sessions and was punctual."),
    GOOD("Good", "Client attended most sessions with few absences."),
    AVERAGE("Average", "Client attended some sessions but missed several."),
    POOR("Poor", "Client missed most or all sessions without valid reason."),
    ABSENT("Absent", "Client did not attend any sessions.");

    private final String status;
    private final String description;

    Attendance(String status, String description) {
        this.status = status;
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return status + ": " + description;
    }
}
