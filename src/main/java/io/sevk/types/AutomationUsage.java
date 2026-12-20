package io.sevk.types;

public class AutomationUsage {
    private int activeWorkflowCount;
    private Integer activeWorkflowLimit;
    private int workflowStepLimit;
    private Integer monthlyEmailLimit;
    private int monthlyEmailsUsed;
    private FreeAllowance freeRuns;
    private int paidRunsUsed;
    private Integer dailyEventLimit;
    private Integer dailyEventsUsed;
    private Integer contactDailyEmailLimit;

    public int getActiveWorkflowCount() {
        return activeWorkflowCount;
    }

    public Integer getActiveWorkflowLimit() {
        return activeWorkflowLimit;
    }

    public int getWorkflowStepLimit() {
        return workflowStepLimit;
    }

    public Integer getMonthlyEmailLimit() {
        return monthlyEmailLimit;
    }

    public int getMonthlyEmailsUsed() {
        return monthlyEmailsUsed;
    }

    public FreeAllowance getFreeRuns() {
        return freeRuns;
    }

    public int getPaidRunsUsed() {
        return paidRunsUsed;
    }

    public Integer getDailyEventLimit() {
        return dailyEventLimit;
    }

    public Integer getDailyEventsUsed() {
        return dailyEventsUsed;
    }

    public Integer getContactDailyEmailLimit() {
        return contactDailyEmailLimit;
    }
}
