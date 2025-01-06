package model;

import enumrations.ContentStatus;
import enumrations.ContentType;

public class Content {
    private String title;
    private ContentType contentType; // Enum: Article, Tip, Recipe
    private ContentStatus status; // Enum: Pending, Approved, Rejected
    public Content(String title, ContentType contentType) {
        this.title = title;
        this.contentType = contentType;
        this.status = ContentStatus.PENDING;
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
}
