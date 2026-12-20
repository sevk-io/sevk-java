package io.sevk.types;

import java.time.Instant;
import java.util.Map;

public class ActivityItem {
    private String id;
    private ActivityType eventType;
    private ActivityAction action;
    private String description;
    private ActivityContactRef contact;
    private ActivityEmailRef email;
    private ActivityBroadcastRef broadcast;
    private String link;
    private String userAgent;
    private Map<String, Object> metadata;
    private Instant createdAt;

    public String getId() {
        return id;
    }

    public ActivityType getEventType() {
        return eventType;
    }

    public ActivityAction getAction() {
        return action;
    }

    public String getDescription() {
        return description;
    }

    public ActivityContactRef getContact() {
        return contact;
    }

    public ActivityEmailRef getEmail() {
        return email;
    }

    public ActivityBroadcastRef getBroadcast() {
        return broadcast;
    }

    public String getLink() {
        return link;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
