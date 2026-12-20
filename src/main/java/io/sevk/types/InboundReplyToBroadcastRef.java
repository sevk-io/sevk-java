package io.sevk.types;

import java.time.Instant;

public class InboundReplyToBroadcastRef {
    private String id;
    private String name;
    private String subject;
    private BroadcastLifecycleStatus status;
    private Instant createdAt;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }

    public BroadcastLifecycleStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
