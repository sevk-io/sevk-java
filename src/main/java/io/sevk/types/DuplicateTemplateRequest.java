package io.sevk.types;

public class DuplicateTemplateRequest {
    private String title;

    public DuplicateTemplateRequest title(String title) {
        this.title = title;
        return this;
    }

    public String getTitle() {
        return title;
    }
}
