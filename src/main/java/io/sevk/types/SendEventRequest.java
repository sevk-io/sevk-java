package io.sevk.types;

import java.util.Map;

public class SendEventRequest {
    private String name;
    private String contactId;
    private String email;
    private String externalId;
    private Map<String, Object> data;
    private Map<String, Object> contactData;
    private String occurredAt;
    private Boolean backfill;

    private SendEventRequest(String name, String contactId, String email, String externalId) {
        this.name = name;
        this.contactId = contactId;
        this.email = email;
        this.externalId = externalId;
    }

    /** Creates an event for a contact id. */
    public static SendEventRequest forContact(String name, String contactId) {
        return new SendEventRequest(name, contactId, null, null);
    }

    /** Creates an event for an email address. */
    public static SendEventRequest forEmail(String name, String email) {
        return new SendEventRequest(name, null, email, null);
    }

    /** Creates an event for an email address and an external id. */
    public static SendEventRequest forEmail(String name, String email, String externalId) {
        return new SendEventRequest(name, null, email, externalId);
    }

    /** Creates an event for an external id. */
    public static SendEventRequest forExternalId(String name, String externalId) {
        return new SendEventRequest(name, null, null, externalId);
    }

    public SendEventRequest data(Map<String, Object> data) {
        this.data = data;
        return this;
    }

    public SendEventRequest contactData(Map<String, Object> contactData) {
        this.contactData = contactData;
        return this;
    }

    public SendEventRequest occurredAt(String occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    public SendEventRequest backfill(Boolean backfill) {
        this.backfill = backfill;
        return this;
    }

    public String getName() {
        return name;
    }

    public String getContactId() {
        return contactId;
    }

    public String getEmail() {
        return email;
    }

    public String getExternalId() {
        return externalId;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public Map<String, Object> getContactData() {
        return contactData;
    }

    public String getOccurredAt() {
        return occurredAt;
    }

    public Boolean getBackfill() {
        return backfill;
    }
}
