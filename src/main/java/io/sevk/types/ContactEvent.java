package io.sevk.types;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public class ContactEvent {
    private String id;
    private String name;
    private String contactId;
    private String contactEmail;
    private Map<String, Object> data;
    private EventSource source;
    private boolean backfill;
    private int depth;
    private List<EventOutcome> outcomes;
    private Instant occurredAt;
    private Instant dispatchedAt;
    private Instant createdAt;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContactId() {
        return contactId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public EventSource getSource() {
        return source;
    }

    public boolean isBackfill() {
        return backfill;
    }

    public int getDepth() {
        return depth;
    }

    public List<EventOutcome> getOutcomes() {
        return outcomes;
    }

    public Instant getOccurredAt() {
        return occurredAt;
    }

    public Instant getDispatchedAt() {
        return dispatchedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
