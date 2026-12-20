package io.sevk.types;

import java.util.List;

public class CreateContactBatchRequest {
    private List<CreateContactRequest> contacts;
    private String audienceId;
    private String topicId;
    private Boolean triggerWorkflows;

    public CreateContactBatchRequest() {
    }

    public CreateContactBatchRequest(List<CreateContactRequest> contacts) {
        this.contacts = contacts;
    }

    public CreateContactBatchRequest contacts(List<CreateContactRequest> contacts) {
        this.contacts = contacts;
        return this;
    }

    public CreateContactBatchRequest audienceId(String audienceId) {
        this.audienceId = audienceId;
        return this;
    }

    public CreateContactBatchRequest topicId(String topicId) {
        this.topicId = topicId;
        return this;
    }

    public CreateContactBatchRequest triggerWorkflows(Boolean triggerWorkflows) {
        this.triggerWorkflows = triggerWorkflows;
        return this;
    }

    public List<CreateContactRequest> getContacts() {
        return contacts;
    }

    public String getAudienceId() {
        return audienceId;
    }

    public String getTopicId() {
        return topicId;
    }

    public Boolean getTriggerWorkflows() {
        return triggerWorkflows;
    }
}
