package io.sevk.types;

import java.util.List;

public class SendEmailRequest extends EmailFields<SendEmailRequest> {
    private StringOrList to;
    private String scheduledAt;

    public SendEmailRequest() {
    }

    public SendEmailRequest(String from, String to, String subject) {
        this(from, StringOrList.of(to), subject);
    }

    public SendEmailRequest(String from, List<String> to, String subject) {
        this(from, StringOrList.of(to), subject);
    }

    public SendEmailRequest(String from, StringOrList to, String subject) {
        super(from, subject);
        this.to = to;
    }

    public SendEmailRequest to(String to) {
        this.to = StringOrList.of(to);
        return this;
    }

    public SendEmailRequest to(List<String> to) {
        this.to = StringOrList.of(to);
        return this;
    }

    public SendEmailRequest to(StringOrList to) {
        this.to = to;
        return this;
    }

    public SendEmailRequest scheduledAt(String scheduledAt) {
        this.scheduledAt = scheduledAt;
        return this;
    }

    public StringOrList getTo() {
        return to;
    }

    public String getScheduledAt() {
        return scheduledAt;
    }

    @Override
    protected SendEmailRequest self() {
        return this;
    }
}
