package io.sevk.types;

public class UpdateContactRequest extends ContactUpdateFields<UpdateContactRequest> {
    private String email;

    public UpdateContactRequest email(String email) {
        this.email = email;
        return this;
    }

    public String getEmail() {
        return email;
    }

    @Override
    protected UpdateContactRequest self() {
        return this;
    }
}
