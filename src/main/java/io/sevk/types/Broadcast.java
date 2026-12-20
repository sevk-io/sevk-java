package io.sevk.types;

import java.util.List;

public class Broadcast extends BroadcastSummary {
    private List<BroadcastVariant> variants;
    private BroadcastAbTest abTest;

    public List<BroadcastVariant> getVariants() {
        return variants;
    }

    public BroadcastAbTest getAbTest() {
        return abTest;
    }
}
