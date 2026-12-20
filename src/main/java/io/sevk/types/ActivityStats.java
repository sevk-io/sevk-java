package io.sevk.types;

public class ActivityStats {
    private int sentCount;
    private int deliveredCount;
    private int openedCount;
    private int clickedCount;
    private int bouncedCount;
    private int marketingCount;
    private int transactionalCount;
    private ActivityRates rates;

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

    public int getBouncedCount() {
        return bouncedCount;
    }

    public int getMarketingCount() {
        return marketingCount;
    }

    public int getTransactionalCount() {
        return transactionalCount;
    }

    public ActivityRates getRates() {
        return rates;
    }
}
