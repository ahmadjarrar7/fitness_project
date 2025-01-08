package model;

import enumrations.ContentStatus;
import enumrations.ContentType;

public class Content {
    private final String title;
    private final ContentType contentType; // Enum: Article, Tip, Recipe
    private ContentStatus status; // Enum: Pending, Approved, Rejected
    private final String description;
    public Content(String title, ContentType contentType,String description) {
        this.title = title;
        this.contentType = contentType;
        this.status = ContentStatus.PENDING;
        this.description = description;
    }
    public void approve() {
        this.status = ContentStatus.APPROVED;
    }

    public void reject() {
        this.status = ContentStatus.REJECTED;
    }

    @Override
    public String toString() {
        return "Content Details:\n" +
                "-----------------\n" +
                "Title: " + title + "\n" +
                "Description: " + description + "\n" +
                "Type: " + contentType + "\n" +
                "Status: " + status + "\n";
    }
}
