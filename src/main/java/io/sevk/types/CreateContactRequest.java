package io.sevk.types;

import java.util.Map;

public class CreateContactRequest {
    private String email;
    private String externalId;
    private Boolean subscribed;
    private Map<String, Object> data;

    public CreateContactRequest() {
    }

    public CreateContactRequest(String email) {
        this.email = email;
    }

    public CreateContactRequest email(String email) {
        this.email = email;
        return this;
    }

    public CreateContactRequest externalId(String externalId) {
        this.externalId = externalId;
        return this;
    }

    public CreateContactRequest subscribed(Boolean subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public CreateContactRequest data(Map<String, Object> data) {
        this.data = data;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public String getExternalId() {
        return externalId;
    }

    public Boolean getSubscribed() {
        return subscribed;
    }

    public Map<String, Object> getData() {
        return data;
    }
}
