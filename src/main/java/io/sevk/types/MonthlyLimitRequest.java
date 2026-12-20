package io.sevk.types;

public abstract class MonthlyLimitRequest {
    private final Integer monthlyEmailLimit;

    protected MonthlyLimitRequest(Integer monthlyEmailLimit) {
        this.monthlyEmailLimit = monthlyEmailLimit;
    }

    public Integer getMonthlyEmailLimit() {
        return monthlyEmailLimit;
    }
}
