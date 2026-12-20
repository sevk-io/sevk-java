package io.sevk.types;

public class Audience extends AudienceMutationResponse {
    private long contactsCount;
    private long subscribedContactsCount;
    private long broadcastsCount;
    private long topicsCount;
    private long segmentsCount;

    public long getContactsCount() {
        return contactsCount;
    }

    public long getSubscribedContactsCount() {
        return subscribedContactsCount;
    }

    public long getBroadcastsCount() {
        return broadcastsCount;
    }

    public long getTopicsCount() {
        return topicsCount;
    }

    public long getSegmentsCount() {
        return segmentsCount;
    }
}
