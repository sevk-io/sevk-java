package io.sevk.types;

public class InboundStatsCounts {
    private int RECEIVED;
    private int PROCESSED;
    private int BOUNCED;
    private int BLOCKED;
    private int FAILED;

    public int getRECEIVED() {
        return RECEIVED;
    }

    public int getPROCESSED() {
        return PROCESSED;
    }

    public int getBOUNCED() {
        return BOUNCED;
    }

    public int getBLOCKED() {
        return BLOCKED;
    }

    public int getFAILED() {
        return FAILED;
    }
}
