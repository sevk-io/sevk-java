package io.sevk.types;

public class RemoveContactResponse {
    private String audienceId;
    private String contactId;
    private boolean removed;

    public String getAudienceId() {
        return audienceId;
    }

    public String getContactId() {
        return contactId;
    }

    public boolean isRemoved() {
        return removed;
    }
}
