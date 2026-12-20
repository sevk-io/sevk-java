package io.sevk.types;

public class BroadcastCostEstimate {
    private String estimatedCost;
    private String emailPrice;
    private int recipientCount;
    private String currentBalance;
    private boolean hasSufficientBalance;
    private String shortfall;
    private int availableFreeEmailsCount;
    private int freeEmailsCount;
    private int paidEmailsCount;

    public String getEstimatedCost() {
        return estimatedCost;
    }

    public String getEmailPrice() {
        return emailPrice;
    }

    public int getRecipientCount() {
        return recipientCount;
    }

    public String getCurrentBalance() {
        return currentBalance;
    }

    public boolean getHasSufficientBalance() {
        return hasSufficientBalance;
    }

    public String getShortfall() {
        return shortfall;
    }

    public int getAvailableFreeEmailsCount() {
        return availableFreeEmailsCount;
    }

    public int getFreeEmailsCount() {
        return freeEmailsCount;
    }

    public int getPaidEmailsCount() {
        return paidEmailsCount;
    }
}
