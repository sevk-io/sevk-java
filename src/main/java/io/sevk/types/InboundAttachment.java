package io.sevk.types;

import java.time.Instant;

public class InboundAttachment {
    private String id;
    private Instant createdAt;
    private String filename;
    private String contentType;
    private String contentId;
    private long size;

    public String getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public String getFilename() {
        return filename;
    }

    public String getContentType() {
        return contentType;
    }

    public String getContentId() {
        return contentId;
    }

    public long getSize() {
        return size;
    }
}
