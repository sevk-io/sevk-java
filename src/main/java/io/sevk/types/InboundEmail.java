package io.sevk.types;

import java.time.Instant;
import java.util.List;

public class InboundEmail extends InboundEmailBase {
    private List<String> cc;
    private String inReplyTo;
    private List<String> references;
    private Object headers;
    private String projectId;
    private Instant processedAt;
    private Instant updatedAt;
    private String text;
    private String html;
    private List<InboundAttachment> attachments;
    private EmailReference replyToEmail;
    private InboundReplyToBroadcastRef replyToBroadcast;

    public List<String> getCc() {
        return cc;
    }

    public String getInReplyTo() {
        return inReplyTo;
    }

    public List<String> getReferences() {
        return references;
    }

    public Object getHeaders() {
        return headers;
    }

    public String getProjectId() {
        return projectId;
    }

    public Instant getProcessedAt() {
        return processedAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public String getText() {
        return text;
    }

    public String getHtml() {
        return html;
    }

    public List<InboundAttachment> getAttachments() {
        return attachments;
    }

    public EmailReference getReplyToEmail() {
        return replyToEmail;
    }

    public InboundReplyToBroadcastRef getReplyToBroadcast() {
        return replyToBroadcast;
    }
}
