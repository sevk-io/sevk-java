package io.sevk.types;

public class UpdateContactBatchEntry extends ContactUpdateFields<UpdateContactBatchEntry> {
    private String email;

    public UpdateContactBatchEntry() {
    }

    public UpdateContactBatchEntry(String email) {
        this.email = email;
    }

    public UpdateContactBatchEntry email(String email) {
        this.email = email;
        return this;
    }

    public String getEmail() {
        return email;
    }

    @Override
    protected UpdateContactBatchEntry self() {
        return this;
    }
}
