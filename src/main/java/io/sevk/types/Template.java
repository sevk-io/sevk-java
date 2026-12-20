package io.sevk.types;

import java.time.Instant;

public class Template {
    private String id;
    private String title;
    private String content;
    private ContentStyle style;
    private String projectId;
    private Instant createdAt;
    private Instant updatedAt;

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public ContentStyle getStyle() {
        return style;
    }

    public String getProjectId() {
        return projectId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
