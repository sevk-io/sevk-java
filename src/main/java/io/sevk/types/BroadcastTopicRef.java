package io.sevk.types;

public class BroadcastTopicRef {
    private String id;
    private String name;
    private int contactsCount;
    private int subscribedContactsCount;
    private int broadcastsCount;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getContactsCount() {
        return contactsCount;
    }

    public int getSubscribedContactsCount() {
        return subscribedContactsCount;
    }

    public int getBroadcastsCount() {
        return broadcastsCount;
    }
}
