package io.sevk.types;

import java.util.List;

public class SendEmailBatchRequest {
    private List<SendEmailBatchItem> emails;

    public SendEmailBatchRequest() {
    }

    public SendEmailBatchRequest(List<SendEmailBatchItem> emails) {
        this.emails = emails;
    }

    public SendEmailBatchRequest emails(List<SendEmailBatchItem> emails) {
        this.emails = emails;
        return this;
    }

    public List<SendEmailBatchItem> getEmails() {
        return emails;
    }
}
