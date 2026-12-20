package io.sevk.types;

public class CreateBroadcastRequest extends BroadcastFields<CreateBroadcastRequest> {
    public CreateBroadcastRequest() {
    }

    public CreateBroadcastRequest(String name, String subject, String senderName, String domainId) {
        super(name, subject, senderName, domainId);
    }

    @Override
    public CreateBroadcastRequest name(String name) {
        return super.name(name);
    }

    @Override
    public CreateBroadcastRequest subject(String subject) {
        return super.subject(subject);
    }

    @Override
    public CreateBroadcastRequest senderName(String senderName) {
        return super.senderName(senderName);
    }

    @Override
    public CreateBroadcastRequest domainId(String domainId) {
        return super.domainId(domainId);
    }

    @Override
    protected CreateBroadcastRequest self() {
        return this;
    }
}
