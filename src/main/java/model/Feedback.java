package model;

import enumrations.FeedbackStatus;
import enumrations.FeedbackType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Feedback {
    private final String feedbackId;
    private final String submittedBy; // User ID or name of the submitter
    private final String content; // The feedback or complaint message
    private final FeedbackType type; // Enum: FEEDBACK or COMPLAINT
    private FeedbackStatus status; // Enum: PENDING, RESOLVED
    private final LocalDateTime submittedAt; // Timestamp for submission
    private String adminResponse; // Optional response from Admin

    public Feedback(String submittedBy, String content, FeedbackType type) {
        this.submittedBy = submittedBy;
        this.content = content;
        this.type = type;
        this.status = FeedbackStatus.PENDING;
        this.submittedAt = LocalDateTime.now();
        this.adminResponse = null; // No response initially
        Random rand = new Random();
        this.feedbackId = rand.toString();
    }

    // Getters and setters for all fields
    public String getFeedbackId() {
        return feedbackId;
    }

    public String getContent() {
        return content;
    }

    public FeedbackStatus getStatus() {
        return status;
    }

    public String getSubmittedAt() {
        // Format the date in a readable format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");
        return submittedAt.format(formatter);
    }


    public void respond(String response) {
        this.adminResponse = response;
        this.status = FeedbackStatus.RESOLVED;
    }

    @Override
    public String toString() {
        return String.format("""
        Feedback Details:
        ----------------------------------
        ID: %s
        Submitted By: %s
        Type: %s
        Status: %s
        Submitted At: %s
        Content: %s
        Admin Response: %s
        ----------------------------------
        """,
                feedbackId,
                submittedBy,
                type,
                status,
                getSubmittedAt(),
                content,
                adminResponse != null ? adminResponse : "No response yet"
        );
    }

}
