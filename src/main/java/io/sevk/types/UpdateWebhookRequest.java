package io.sevk.types;

import java.util.List;

public class UpdateWebhookRequest {
    private String url;
    private List<WebhookEventType> events;
    private Boolean enabled;

    public UpdateWebhookRequest url(String url) {
        this.url = url;
        return this;
    }

    public UpdateWebhookRequest events(List<WebhookEventType> events) {
        this.events = events;
        return this;
    }

    public UpdateWebhookRequest enabled(Boolean enabled) {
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
