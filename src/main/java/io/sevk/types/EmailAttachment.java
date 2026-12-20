package io.sevk.types;

public class EmailAttachment {
    private String filename;
    private String content;
    private String contentType;
    private String contentId;

    public EmailAttachment() {
    }

    public EmailAttachment(String filename, String content, String contentType) {
        this.filename = filename;
        this.content = content;
        this.contentType = contentType;
    }

    public EmailAttachment filename(String filename) {
        this.filename = filename;
        return this;
    }

    public EmailAttachment content(String content) {
        this.content = content;
        return this;
    }

    public EmailAttachment contentType(String contentType) {
        this.contentType = contentType;
        return this;
    }

    public EmailAttachment contentId(String contentId) {
        this.contentId = contentId;
        return this;
    }

    public String getFilename() {
        return filename;
    }

    public String getContent() {
        return content;
    }

    public String getContentType() {
        return contentType;
    }

    public String getContentId() {
        return contentId;
    }
}
