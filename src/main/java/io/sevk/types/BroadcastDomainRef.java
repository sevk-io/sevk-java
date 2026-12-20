package io.sevk.types;

public class BroadcastDomainRef {
    private String id;
    private String domain;
    private String senderName;
    private boolean verified;

    public String getId() {
        return id;
    }

    public String getDomain() {
        return domain;
    }

    public String getSenderName() {
        return senderName;
    }

    public boolean getVerified() {
        return verified;
    }
}
