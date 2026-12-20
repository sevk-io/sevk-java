package io.sevk.types;

public class UpdateBroadcastRequest extends BroadcastFields<UpdateBroadcastRequest> {
    @Override
    public UpdateBroadcastRequest name(String name) {
        return super.name(name);
    }

    @Override
    public UpdateBroadcastRequest subject(String subject) {
        return super.subject(subject);
    }

    @Override
    public UpdateBroadcastRequest senderName(String senderName) {
        return super.senderName(senderName);
    }

    @Override
    public UpdateBroadcastRequest domainId(String domainId) {
        return super.domainId(domainId);
    }

    @Override
    protected UpdateBroadcastRequest self() {
        return this;
    }
}
