package MainClasses;

import java.util.ArrayList;
import java.util.List;

public class ContentManagementSystem {
    private final List<Content> contentList;
    private final List<Content> approvedContentList;
    private final List<Content> rejectedContentList;

    public ContentManagementSystem() {
        this.contentList = new ArrayList<>();
        this.approvedContentList = new ArrayList<>();
        this.rejectedContentList = new ArrayList<>();
    }

    public void submitContent(Content content) {
        contentList.add(content);
    }

    public void approveContent(Content content) {
        content.approve();
        approvedContentList.add(content);
        contentList.remove(content);
    }

    public void rejectContent(Content content) {
        content.reject();
        rejectedContentList.add(content);
        contentList.remove(content);
    }

    public List<Content> viewPendingContent() {
        return contentList;
    }

    public List<Content> viewApprovedContent() {
        return approvedContentList;
    }

    public List<Content> viewRejectedContent() {
        return rejectedContentList;
    }
}
