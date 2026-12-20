package io.sevk.types;

import java.util.List;

public class UpdateContactBatchRequest {
    private List<UpdateContactBatchEntry> contacts;
    private Boolean triggerWorkflows;

    public UpdateContactBatchRequest() {
    }

    public UpdateContactBatchRequest(List<UpdateContactBatchEntry> contacts) {
        this.contacts = contacts;
    }

    public UpdateContactBatchRequest contacts(List<UpdateContactBatchEntry> contacts) {
        this.contacts = contacts;
        return this;
    }

    public UpdateContactBatchRequest triggerWorkflows(Boolean triggerWorkflows) {
        this.triggerWorkflows = triggerWorkflows;
        return this;
    }

    public List<UpdateContactBatchEntry> getContacts() {
        return contacts;
    }

    public Boolean getTriggerWorkflows() {
        return triggerWorkflows;
    }
}
