package io.sevk.types;

import java.util.List;

public class CreateWebhookRequest {
    private String url;
    private List<WebhookEventType> events;
    private Boolean enabled;

    public CreateWebhookRequest() {
    }

    public CreateWebhookRequest(String url, List<WebhookEventType> events) {
        this.url = url;
        this.events = events;
    }

    public CreateWebhookRequest url(String url) {
        this.url = url;
        return this;
    }

    public CreateWebhookRequest events(List<WebhookEventType> events) {
        this.events = events;
        return this;
    }

    public CreateWebhookRequest enabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public String getUrl() {
        return url;
    }

    public List<WebhookEventType> getEvents() {
        return events;
    }

    public Boolean getEnabled() {
        return enabled;
    }
}
