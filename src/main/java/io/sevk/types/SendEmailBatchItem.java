package io.sevk.types;

public class SendEmailBatchItem extends EmailFields<SendEmailBatchItem> {
    private String to;

    public SendEmailBatchItem() {
    }

    public SendEmailBatchItem(String from, String to, String subject) {
        super(from, subject);
        this.to = to;
    }

    public SendEmailBatchItem to(String to) {
        this.to = to;
        return this;
    }

    public String getTo() {
        return to;
    }

    @Override
    protected SendEmailBatchItem self() {
        return this;
    }
}
