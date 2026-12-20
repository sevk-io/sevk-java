package io.sevk.types;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public class EventDefinition {
    private String name;
    private Map<String, EventDataType> schema;
    private List<String> dataKeys;
    private Instant lastSeenAt;
    private Instant createdAt;

    public String getName() {
        return name;
    }

    public Map<String, EventDataType> getSchema() {
        return schema;
    }

    public List<String> getDataKeys() {
        return dataKeys;
    }

    public Instant getLastSeenAt() {
        return lastSeenAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
