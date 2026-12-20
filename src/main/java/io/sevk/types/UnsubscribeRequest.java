package io.sevk.types;

public class UnsubscribeRequest {
    private String email;
    private String contactId;
    private String broadcastId;

    public UnsubscribeRequest email(String email) {
        this.email = email;
        return this;
    }

    public UnsubscribeRequest contactId(String contactId) {
        this.contactId = contactId;
        return this;
    }

    public UnsubscribeRequest broadcastId(String broadcastId) {
        this.broadcastId = broadcastId;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public String getContactId() {
        return contactId;
    }

    public String getBroadcastId() {
        return broadcastId;
    }
}
