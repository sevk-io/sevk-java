package io.sevk.types;

public class WorkflowDetail extends WorkflowSummary {
    private boolean hasUnpublishedChanges;
    private WorkflowPublishedVersion publishedVersion;

    public boolean isHasUnpublishedChanges() {
        return hasUnpublishedChanges;
    }

    public WorkflowPublishedVersion getPublishedVersion() {
        return publishedVersion;
    }
}
