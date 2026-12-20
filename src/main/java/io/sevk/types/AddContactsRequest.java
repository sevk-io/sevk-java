package io.sevk.types;

import java.util.List;

public class AddContactsRequest {
    private List<String> contactIds;

    public AddContactsRequest(List<String> contactIds) {
        this.contactIds = contactIds;
    }

    public List<String> getContactIds() {
        return contactIds;
    }
}
