package io.sevk.types;

public class BroadcastAudienceRef extends BroadcastTopicRef {
    private int topicsCount;
    private int segmentsCount;

    public int getTopicsCount() {
        return topicsCount;
    }

    public int getSegmentsCount() {
        return segmentsCount;
    }
}
