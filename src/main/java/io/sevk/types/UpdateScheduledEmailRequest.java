package io.sevk.types;

public class UpdateScheduledEmailRequest {
    private String scheduledAt;

    public UpdateScheduledEmailRequest() {
    }

    public UpdateScheduledEmailRequest(String scheduledAt) {
        this.scheduledAt = scheduledAt;
    }

    public UpdateScheduledEmailRequest scheduledAt(String scheduledAt) {
        this.scheduledAt = scheduledAt;
        return this;
    }

    public String getScheduledAt() {
        return scheduledAt;
    }
}
