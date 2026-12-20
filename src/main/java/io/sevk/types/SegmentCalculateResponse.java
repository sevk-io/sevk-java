package io.sevk.types;

import java.time.Instant;

public class SegmentCalculateResponse {
    private int contactsCount;
    private String segmentId;
    private String segmentName;
    private Instant lastRunAt;

    public int getContactsCount() {
        return contactsCount;
    }

    public String getSegmentId() {
        return segmentId;
    }

    public String getSegmentName() {
        return segmentName;
    }

    public Instant getLastRunAt() {
        return lastRunAt;
    }
}
