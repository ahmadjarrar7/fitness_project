package model;

import java.util.ArrayList;
import java.util.List;

public class ContentManagementSystem {
    private final List<Content> contentList;


    public ContentManagementSystem() {
        this.contentList = new ArrayList<>();

    }


    public List<Content> viewPendingContent() {
        return contentList;
    }


}
