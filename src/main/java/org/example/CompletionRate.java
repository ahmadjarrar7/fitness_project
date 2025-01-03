package org.example;

public enum CompletionRate {
    NOT_STARTED("Not Started", 0, "Client hasn't started the program yet"),
    IN_PROGRESS("In Progress", 1, "Client is currently progressing in the program"),
    COMPLETED("Completed", 100, "Client has completed the program");

    private final String status;
    private final int progressPercentage;
    private final String description;

    CompletionRate(String status, int progressPercentage, String description) {
        this.status = status;
        this.progressPercentage = progressPercentage;
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return status + ": " + description + " (" + progressPercentage + "%)";
    }
}
