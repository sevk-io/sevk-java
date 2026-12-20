package io.sevk.resources;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import io.sevk.SevkClient;
import io.sevk.types.CreateWorkflowRequest;
import io.sevk.types.DeleteResponse;
import io.sevk.types.DuplicateWorkflowRequest;
import io.sevk.types.ListWorkflowsParams;
import io.sevk.types.ResumeWorkflowRequest;
import io.sevk.types.UpdateWorkflowRequest;
import io.sevk.types.Workflow;
import io.sevk.types.WorkflowDetail;
import io.sevk.types.WorkflowListResponse;
import io.sevk.types.WorkflowStats;
import java.util.HashMap;
import java.util.Map;

public class Workflows {
    private final SevkClient client;
    private final WorkflowExecutions executions;

    public Workflows(SevkClient client) {
        this.client = client;
        this.executions = new WorkflowExecutions(client);
    }

    public WorkflowExecutions executions() {
        return executions;
    }

    /** Lists workflows. */
    public WorkflowListResponse list() {
        return list(null);
    }

    /** Lists workflows. */
    public WorkflowListResponse list(ListWorkflowsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getStatus() != null) {
                queryParams.put("status", params.getStatus().name());
            }
        }

        return client.get("/workflows", queryParams, WorkflowListResponse.class);
    }

    /** Gets a workflow. */
    public WorkflowDetail get(String id) {
        return client.get(SevkClient.path("workflows", id), WorkflowDetail.class);
    }

    /** Creates a draft workflow. */
    public Workflow create(CreateWorkflowRequest request) {
        return client.post("/workflows", request, Workflow.class);
    }

    /** Updates the draft of a workflow. */
    public Workflow update(String id, UpdateWorkflowRequest request) {
        if (request == null) {
            return client.put(SevkClient.path("workflows", id), null, Workflow.class);
        }

        JsonObject body = client.serializeObject(request);

        if (request.isEntrySet() && request.getEntry() == null) {
            body.add("entry", JsonNull.INSTANCE);
        }
        if (request.isTimezoneSet() && request.getTimezone() == null) {
            body.add("timezone", JsonNull.INSTANCE);
        }
        if (request.isSendWindowSet() && request.getSendWindow() == null) {
            body.add("sendWindow", JsonNull.INSTANCE);
        }
        if (request.isLayoutSet() && request.getLayout() == null) {
            body.add("layout", JsonNull.INSTANCE);
        }
        if (request.isAudienceIdSet() && request.getAudienceId() == null) {
            body.add("audienceId", JsonNull.INSTANCE);
        }
        if (request.isTopicIdSet() && request.getTopicId() == null) {
            body.add("topicId", JsonNull.INSTANCE);
        }

        return client.put(SevkClient.path("workflows", id), body, Workflow.class);
    }

    /** Deletes a workflow. */
    public DeleteResponse delete(String id) {
        return client.delete(SevkClient.path("workflows", id), DeleteResponse.class);
    }

    /** Duplicates a workflow into a new draft. */
    public Workflow duplicate(String id) {
        return client.post(SevkClient.path("workflows", id, "duplicate"), Workflow.class);
    }

    /** Duplicates a workflow into a new draft. */
    public Workflow duplicate(String id, DuplicateWorkflowRequest request) {
        if (request == null) {
            return duplicate(id);
        }

        return client.post(SevkClient.path("workflows", id, "duplicate"), request, Workflow.class);
    }

    /** Publishes the draft of a workflow. */
    public Workflow publish(String id) {
        return client.post(SevkClient.path("workflows", id, "publish"), Workflow.class);
    }

    /** Pauses a workflow. */
    public Workflow pause(String id) {
        return client.post(SevkClient.path("workflows", id, "pause"), Workflow.class);
    }

    /** Resumes a paused workflow. */
    public Workflow resume(String id, ResumeWorkflowRequest request) {
        return client.post(SevkClient.path("workflows", id, "resume"), request, Workflow.class);
    }

    /** Archives a workflow. */
    public Workflow archive(String id) {
        return client.post(SevkClient.path("workflows", id, "archive"), Workflow.class);
    }

    /** Gets the counters of a workflow. */
    public WorkflowStats stats(String id) {
        return client.get(SevkClient.path("workflows", id, "stats"), WorkflowStats.class);
    }
}
