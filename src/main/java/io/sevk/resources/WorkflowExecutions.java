package io.sevk.resources;

import io.sevk.SevkClient;
import io.sevk.types.ListWorkflowExecutionsParams;
import io.sevk.types.WorkflowExecution;
import io.sevk.types.WorkflowExecutionDetail;
import io.sevk.types.WorkflowExecutionListResponse;
import java.util.HashMap;
import java.util.Map;

public class WorkflowExecutions {
    private final SevkClient client;

    public WorkflowExecutions(SevkClient client) {
        this.client = client;
    }

    /** Lists the executions of a workflow. */
    public WorkflowExecutionListResponse list(String workflowId) {
        return list(workflowId, null);
    }

    /** Lists the executions of a workflow. */
    public WorkflowExecutionListResponse list(String workflowId, ListWorkflowExecutionsParams params) {
        Map<String, String> queryParams = new HashMap<>();

        if (params != null) {
            PaginationQuery.addTo(queryParams, params);
            if (params.getStatus() != null) {
                queryParams.put("status", params.getStatus().name());
            }
        }

        return client.get(SevkClient.path("workflows", workflowId, "executions"), queryParams, WorkflowExecutionListResponse.class);
    }

    /** Gets an execution. */
    public WorkflowExecutionDetail get(String workflowId, String executionId) {
        return client.get(
            SevkClient.path("workflows", workflowId, "executions", executionId),
            WorkflowExecutionDetail.class
        );
    }

    /** Cancels an execution. */
    public WorkflowExecution cancel(String workflowId, String executionId) {
        return client.post(
            SevkClient.path("workflows", workflowId, "executions", executionId, "cancel"),
            WorkflowExecution.class
        );
    }

    /** Retries a failed execution. */
    public WorkflowExecution retry(String workflowId, String executionId) {
        return client.post(
            SevkClient.path("workflows", workflowId, "executions", executionId, "retry"),
            WorkflowExecution.class
        );
    }
}
