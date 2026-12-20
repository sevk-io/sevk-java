package io.sevk.types;

public class InboundEmailSummary extends InboundEmailBase {
    private InboundReplyEmailSummary replyToEmail;
    private InboundReplyBroadcastSummary replyToBroadcast;

    public InboundReplyEmailSummary getReplyToEmail() {
        return replyToEmail;
    }

    public InboundReplyBroadcastSummary getReplyToBroadcast() {
        return replyToBroadcast;
    }
}
