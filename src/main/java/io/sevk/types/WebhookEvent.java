package io.sevk.types;

public class WebhookEvent {
    private WebhookEventType name;
    private WebhookEventCategory category;
    private String description;

    public WebhookEventType getName() {
        return name;
    }

    public WebhookEventCategory getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }
}
