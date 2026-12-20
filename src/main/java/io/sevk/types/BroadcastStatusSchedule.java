package io.sevk.types;

import java.time.Instant;

public class BroadcastStatusSchedule {
    private Instant scheduledAt;
    private long timeUntilSendMs;
    private boolean isPastDue;

    public Instant getScheduledAt() {
        return scheduledAt;
    }

    public long getTimeUntilSendMs() {
        return timeUntilSendMs;
    }

    public boolean getIsPastDue() {
        return isPastDue;
    }
}
