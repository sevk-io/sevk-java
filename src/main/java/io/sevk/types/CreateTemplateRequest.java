package io.sevk.types;

public class CreateTemplateRequest {
    private String title;
    private String content;
    private ContentStyle style;

    public CreateTemplateRequest() {
    }

    public CreateTemplateRequest(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public CreateTemplateRequest title(String title) {
        this.title = title;
        return this;
    }

    public CreateTemplateRequest content(String content) {
        this.content = content;
        return this;
    }

    public CreateTemplateRequest style(ContentStyle style) {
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
