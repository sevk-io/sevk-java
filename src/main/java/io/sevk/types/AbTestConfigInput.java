package io.sevk.types;

public class AbTestConfigInput {
    private Integer testPercent;
    private Integer evalAfterMinutes;
    private AbTestMetric winnerMetric;

    public AbTestConfigInput() {
    }

    public AbTestConfigInput(Integer testPercent, Integer evalAfterMinutes) {
        this.testPercent = testPercent;
        this.evalAfterMinutes = evalAfterMinutes;
    }

    public AbTestConfigInput testPercent(Integer testPercent) {
        this.testPercent = testPercent;
        return this;
    }

    public AbTestConfigInput evalAfterMinutes(Integer evalAfterMinutes) {
        this.evalAfterMinutes = evalAfterMinutes;
        return this;
    }

    public AbTestConfigInput winnerMetric(AbTestMetric winnerMetric) {
        this.winnerMetric = winnerMetric;
        return this;
    }

    public Integer getTestPercent() {
        return testPercent;
    }

    public Integer getEvalAfterMinutes() {
        return evalAfterMinutes;
    }

    public AbTestMetric getWinnerMetric() {
        return winnerMetric;
    }
}
