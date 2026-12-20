package io.sevk.types;

public class Topic extends TopicMutationResponse {
    private long contactsCount;
    private long subscribedContactsCount;
    private long broadcastsCount;

    public long getContactsCount() {
        return contactsCount;
    }

    public long getSubscribedContactsCount() {
        return subscribedContactsCount;
    }

    public long getBroadcastsCount() {
        return broadcastsCount;
    }
}
