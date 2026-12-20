package io.sevk.types;

import java.util.List;

public class SendEventBatchRequest {
    private List<SendEventRequest> events;

    public SendEventBatchRequest(List<SendEventRequest> events) {
        this.events = events;
    }

    public List<SendEventRequest> getEvents() {
        return events;
    }
}
