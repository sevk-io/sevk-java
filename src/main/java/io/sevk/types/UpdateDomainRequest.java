package io.sevk.types;

public class UpdateDomainRequest {
    private String email;
    private String senderName;
    private Boolean clickTracking;
    private Boolean openTracking;
    private TlsPolicy tlsPolicy;
    private Boolean inboundEnabled;
    private String inboundPrefix;

    public UpdateDomainRequest inboundPrefix(String inboundPrefix) {
        this.inboundPrefix = inboundPrefix;
        return this;
    }

    public UpdateDomainRequest email(String email) {
        this.email = email;
        return this;
    }

    public UpdateDomainRequest senderName(String senderName) {
        this.senderName = senderName;
        return this;
    }

    public UpdateDomainRequest clickTracking(Boolean clickTracking) {
        this.clickTracking = clickTracking;
        return this;
    }

    public UpdateDomainRequest openTracking(Boolean openTracking) {
        this.openTracking = openTracking;
        return this;
    }

    public UpdateDomainRequest tlsPolicy(TlsPolicy tlsPolicy) {
        this.tlsPolicy = tlsPolicy;
        return this;
    }

    public UpdateDomainRequest inboundEnabled(Boolean inboundEnabled) {
        this.inboundEnabled = inboundEnabled;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public String getSenderName() {
        return senderName;
    }

    public Boolean getClickTracking() {
        return clickTracking;
    }

    public Boolean getOpenTracking() {
        return openTracking;
    }

    public TlsPolicy getTlsPolicy() {
        return tlsPolicy;
    }

    public Boolean getInboundEnabled() {
        return inboundEnabled;
    }

    public String getInboundPrefix() {
        return inboundPrefix;
    }
}
