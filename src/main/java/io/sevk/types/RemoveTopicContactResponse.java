package io.sevk.types;

public class RemoveTopicContactResponse {
    private String topicId;
    private String contactId;
    private boolean removed;

    public String getTopicId() {
        return topicId;
    }

    public String getContactId() {
        return contactId;
    }

    public boolean isRemoved() {
        return removed;
    }
}
