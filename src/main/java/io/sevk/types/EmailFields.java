package io.sevk.types;

import java.util.List;
import java.util.Map;

public abstract class EmailFields<T extends EmailFields<T>> {
    private String from;
    private String subject;
    private String html;
    private String text;
    private transient String markup;
    private StringOrList replyTo;
    private StringOrList cc;
    private StringOrList bcc;
    private List<EmailAttachment> attachments;
    private Boolean openTracking;
    private Boolean clickTracking;
    private Map<String, String> headers;

    protected EmailFields() {
    }

    protected EmailFields(String from, String subject) {
        this.from = from;
        this.subject = subject;
    }

    protected abstract T self();

    public T from(String from) {
        this.from = from;
        return self();
    }

    public T subject(String subject) {
        this.subject = subject;
        return self();
    }

    public T html(String html) {
        this.html = html;
        return self();
    }

    public T text(String text) {
        this.text = text;
        return self();
    }

    public T markup(String markup) {
        this.markup = markup;
        return self();
    }

    public T replyTo(String replyTo) {
        this.replyTo = StringOrList.of(replyTo);
        return self();
    }

    public T replyTo(List<String> replyTo) {
        this.replyTo = StringOrList.of(replyTo);
        return self();
    }

    public T replyTo(StringOrList replyTo) {
        this.replyTo = replyTo;
        return self();
    }

    public T cc(String cc) {
        this.cc = StringOrList.of(cc);
        return self();
    }

    public T cc(List<String> cc) {
        this.cc = StringOrList.of(cc);
        return self();
    }

    public T cc(StringOrList cc) {
        this.cc = cc;
        return self();
    }

    public T bcc(String bcc) {
        this.bcc = StringOrList.of(bcc);
        return self();
    }

    public T bcc(List<String> bcc) {
        this.bcc = StringOrList.of(bcc);
        return self();
    }

    public T bcc(StringOrList bcc) {
        this.bcc = bcc;
        return self();
    }

    public T attachments(List<EmailAttachment> attachments) {
        this.attachments = attachments;
        return self();
    }

    public T openTracking(Boolean openTracking) {
        this.openTracking = openTracking;
        return self();
    }

    public T clickTracking(Boolean clickTracking) {
        this.clickTracking = clickTracking;
        return self();
    }

    public T headers(Map<String, String> headers) {
        this.headers = headers;
        return self();
    }

    public String getFrom() {
        return from;
    }

    public String getSubject() {
        return subject;
    }

    public String getHtml() {
        return html;
    }

    public String getText() {
        return text;
    }

    public String getMarkup() {
        return markup;
    }

    public StringOrList getReplyTo() {
        return replyTo;
    }

    public StringOrList getCc() {
        return cc;
    }

    public StringOrList getBcc() {
        return bcc;
    }

    public List<EmailAttachment> getAttachments() {
        return attachments;
    }

    public Boolean getOpenTracking() {
        return openTracking;
    }

    public Boolean getClickTracking() {
        return clickTracking;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }
}
