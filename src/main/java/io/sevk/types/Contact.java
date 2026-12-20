package io.sevk.types;

import java.time.Instant;
import java.util.Map;

public class Contact extends ContactSummary {
    private Map<String, Object> data;
    private Instant updatedAt;
    private String projectId;
    private Instant lastEventAt;
    private Instant unsubscribedAt;
    private ContactUnsubscribeActor unsubscribedBy;
    private boolean resubscriptionLocked;
    private long bounceCount;
    private Instant lastBouncedAt;

    public Map<String, Object> getData() {
        return data;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public String getProjectId() {
        return projectId;
    }

    public Instant getLastEventAt() {
        return lastEventAt;
    }

    public Instant getUnsubscribedAt() {
        return unsubscribedAt;
    }

    public void setUnsubscribedAt(Instant unsubscribedAt) {
        this.unsubscribedAt = unsubscribedAt;
    }

    public ContactUnsubscribeActor getUnsubscribedBy() {
        return unsubscribedBy;
    }

    public void setUnsubscribedBy(ContactUnsubscribeActor unsubscribedBy) {
        this.unsubscribedBy = unsubscribedBy;
    }

    public boolean getResubscriptionLocked() {
        return resubscriptionLocked;
    }

    public void setResubscriptionLocked(boolean resubscriptionLocked) {
        this.resubscriptionLocked = resubscriptionLocked;
    }

    public long getBounceCount() {
        return bounceCount;
    }

    public void setBounceCount(long bounceCount) {
        this.bounceCount = bounceCount;
    }

    public Instant getLastBouncedAt() {
        return lastBouncedAt;
    }

    public void setLastBouncedAt(Instant lastBouncedAt) {
        this.lastBouncedAt = lastBouncedAt;
    }
}
