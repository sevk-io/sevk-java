package io.sevk.types;

import java.util.List;

public class SendTestRequest {
    private List<String> emails;

    public SendTestRequest() {
    }

    public SendTestRequest(List<String> emails) {
        this.emails = emails;
    }

    public SendTestRequest emails(List<String> emails) {
        this.emails = emails;
        return this;
    }

    public List<String> getEmails() {
        return emails;
    }
}
