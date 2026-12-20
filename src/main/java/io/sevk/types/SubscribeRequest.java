package io.sevk.types;

import java.util.Map;

public class SubscribeRequest {
    private String email;
    private String audienceId;
    private Map<String, Object> data;

    public SubscribeRequest() {
    }

    public SubscribeRequest(String email) {
        this.email = email;
    }

    public SubscribeRequest email(String email) {
        this.email = email;
        return this;
    }

    public SubscribeRequest audienceId(String audienceId) {
        this.audienceId = audienceId;
        return this;
    }

    public SubscribeRequest data(Map<String, Object> data) {
        this.data = data;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public String getAudienceId() {
        return audienceId;
    }

    public Map<String, Object> getData() {
        return data;
    }
}
