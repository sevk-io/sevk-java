package io.sevk.types;

import java.util.List;

public class InboundVerifyResult extends DomainRead {
    private List<InboundMxRecord> inboundMxResolved;
    private String inboundExpectedTarget;

    public List<InboundMxRecord> getInboundMxResolved() {
        return inboundMxResolved;
    }

    public String getInboundExpectedTarget() {
        return inboundExpectedTarget;
    }
}
