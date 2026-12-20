package io.sevk.types;

public class CreateDomainRequest {
    private String domain;
    private String email;
    private String senderName;
    private String region;

    public CreateDomainRequest() {
    }

    public CreateDomainRequest(String domain, String email) {
        this.domain = domain;
        this.email = email;
    }

    public CreateDomainRequest domain(String domain) {
        this.domain = domain;
        return this;
    }

    public CreateDomainRequest email(String email) {
        this.email = email;
        return this;
    }

    public CreateDomainRequest senderName(String senderName) {
        this.senderName = senderName;
        return this;
    }

    public CreateDomainRequest region(String region) {
        this.region = region;
        return this;
    }

    public String getDomain() {
        return domain;
    }

    public String getEmail() {
        return email;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getRegion() {
        return region;
    }
}
