package model;

import enumrations.ContentStatus;
import enumrations.ContentType;

public class Content {
    private String title;
    private ContentType contentType; // Enum: Article, Tip, Recipe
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
    public String getStatus() {
        return status.toString();
    }

    public String getContentType() {
        return contentType.toString();
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Content Details:\n");
        sb.append("-----------------\n");
        sb.append("Title: ").append(title).append("\n");
        sb.append("Description: ").append(description).append("\n");
        sb.append("Type: ").append(contentType).append("\n");
        sb.append("Status: ").append(status).append("\n");
        return sb.toString();
    }
}
