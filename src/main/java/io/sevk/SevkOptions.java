package io.sevk;

public class SevkOptions {
    private String baseUrl = "https://api.sevk.io";
    private int timeout = 30000;

    public SevkOptions() {
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public SevkOptions baseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
        return this;
    }

    public int getTimeout() {
        return timeout;
    }

    public SevkOptions timeout(int timeout) {
        this.timeout = timeout;
        return this;
    }
}
