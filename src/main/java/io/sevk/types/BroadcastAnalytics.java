package io.sevk.types;

public class BroadcastAnalytics {
    private int attemptedCount;
    private int sentCount;
    private int deliveredCount;
    private int openedCount;
    private int clickedCount;
    private int clickCount;
    private int bouncedCount;
    private int failedCount;
    private int unsubscribedCount;
    private BroadcastAnalyticsRates rates;

    public int getAttemptedCount() {
        return attemptedCount;
    }

    public int getSentCount() {
        return sentCount;
    }

    public int getDeliveredCount() {
        return deliveredCount;
    }

    public int getOpenedCount() {
        return openedCount;
    }

    public int getClickedCount() {
        return clickedCount;
    }

    public int getClickCount() {
        return clickCount;
    }

    public int getBouncedCount() {
        return bouncedCount;
    }

    public int getFailedCount() {
        return failedCount;
    }

    public int getUnsubscribedCount() {
        return unsubscribedCount;
    }

    public BroadcastAnalyticsRates getRates() {
        return rates;
    }
}
