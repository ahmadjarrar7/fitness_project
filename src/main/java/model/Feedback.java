package model;

import enumrations.FeedbackStatus;
import enumrations.FeedbackType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Feedback {
    private String feedbackId;
    private String submittedBy; // User ID or name of the submitter
    private String content; // The feedback or complaint message
    private FeedbackType type; // Enum: FEEDBACK or COMPLAINT
    private FeedbackStatus status; // Enum: PENDING, RESOLVED
    private LocalDateTime submittedAt; // Timestamp for submission
    private String adminResponse; // Optional response from Admin

    public Feedback(String feedbackId,String submittedBy, String content, FeedbackType type) {
        this.submittedBy = submittedBy;
        this.content = content;
        this.type = type;
        this.status = FeedbackStatus.PENDING;
        this.submittedAt = LocalDateTime.now();
        this.adminResponse = null; // No response initially
        this.feedbackId = feedbackId;
    }

    // Getters and setters for all fields
    public String getFeedbackId() {
        return feedbackId;
    }
    public void setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
    }
    public String getSubmittedBy() {
        return submittedBy;
    }

    public String getContent() {
        return content;
    }

    public FeedbackType getType() {
        return type;
    }

    public FeedbackStatus getStatus() {
        return status;
    }

    public String getSubmittedAt() {
        // Format the date in a readable format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");
        return submittedAt.format(formatter);
    }

    public String getAdminResponse() {
        return adminResponse;
    }

    public void respond(String response) {
        this.adminResponse = response;
        this.status = FeedbackStatus.RESOLVED;
    }

    @Override
    public String toString() {
        return  String.format(
                "Feedback Details:\n" +
                        "----------------------------------\n" +
                        "ID: %s\n" +
                        "Submitted By: %s\n" +
                        "Type: %s\n" +
                        "Status: %s\n" +
                        "Submitted At: %s\n" +
                        "Content: %s\n" +
                        "Admin Response: %s\n" +
                        "----------------------------------",
                feedbackId,
                submittedBy,
                type,
                status,
                getSubmittedAt(),
                content,
                adminResponse != null ? adminResponse : "No response yet"
        );
    }

    public String getId() {
        return feedbackId;
    }

    public void setStatus(FeedbackStatus newStatus) {
        this.status = newStatus;
    }
}
