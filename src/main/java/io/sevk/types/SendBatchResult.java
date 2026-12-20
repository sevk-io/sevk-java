package io.sevk.types;

public class SendBatchResult {
    private String id;
    private BatchItemError error;

    public String getId() {
        return id;
    }

    public BatchItemError getError() {
        return error;
    }
}
