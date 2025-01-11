package model;

import lanchers.MenusHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class ContentManagementSystem {
    private final List<Content> contentList;
    private static final Logger logger = Logger.getLogger(ContentManagementSystem.class.getName());

    public ContentManagementSystem() {
        this.contentList = new ArrayList<>();
    }
    public void viewAllContent() {
        StringBuilder builder = new StringBuilder();
        if (contentList.isEmpty()) {
            logger.info("No content available.");
        } else {
            for (Content content : contentList) {
                builder.append(content);
                builder.append("\n");
            }
            String g=builder.toString();
            logger.info(g);
        }
    }

    public List<Content> viewPendingContent() {
        return contentList;
    }


}
