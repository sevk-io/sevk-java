package io.sevk.types;

import java.util.List;

public class SendBatchResponse {
    private List<SendBatchResult> results;
    private int successCount;
    private int failedCount;

    public List<SendBatchResult> getResults() {
        return results;
    }

    public int getSuccessCount() {
        return successCount;
    }

    public int getFailedCount() {
        return failedCount;
    }
}
