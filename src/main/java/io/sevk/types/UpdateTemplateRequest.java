package io.sevk.types;

public class UpdateTemplateRequest {
    private String title;
    private String content;
    private ContentStyle style;

    public UpdateTemplateRequest title(String title) {
        this.title = title;
        return this;
    }

    public UpdateTemplateRequest content(String content) {
        this.content = content;
        return this;
    }

    public UpdateTemplateRequest style(ContentStyle style) {
        this.style = style;
        return this;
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
}
