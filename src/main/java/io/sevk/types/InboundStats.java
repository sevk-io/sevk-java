package io.sevk.types;

public class InboundStats {
    private int totalCount;
    private InboundStatsCounts countsByStatus;
    private int spamCount;
    private int blocklistRejectedCount;

    public int getTotalCount() {
        return totalCount;
    }

    public InboundStatsCounts getCountsByStatus() {
        return countsByStatus;
    }

    public int getSpamCount() {
        return spamCount;
    }

    public int getBlocklistRejectedCount() {
        return blocklistRejectedCount;
    }
}
