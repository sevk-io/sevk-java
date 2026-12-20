package io.sevk.types;

import java.util.List;

public class ContactBatchResponse {
    private List<ContactBatchResult> results;
    private int successCount;
    private int failedCount;

    public List<ContactBatchResult> getResults() {
        return results;
    }

    public int getSuccessCount() {
        return successCount;
    }

    public int getFailedCount() {
        return failedCount;
    }
}
