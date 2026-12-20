package io.sevk.types;

public class AddInboundBlocklistRequest {
    private InboundBlocklistType type;
    private String value;
    private String reason;

    public AddInboundBlocklistRequest() {
    }

    public AddInboundBlocklistRequest(InboundBlocklistType type, String value) {
        this.type = type;
        this.value = value;
    }

    public AddInboundBlocklistRequest type(InboundBlocklistType type) {
        this.type = type;
        return this;
    }

    public AddInboundBlocklistRequest value(String value) {
        this.value = value;
        return this;
    }

    public AddInboundBlocklistRequest reason(String reason) {
        this.reason = reason;
        return this;
    }

    public InboundBlocklistType getType() {
        return type;
    }

    public String getValue() {
        return value;
    }

    public String getReason() {
        return reason;
    }
}
