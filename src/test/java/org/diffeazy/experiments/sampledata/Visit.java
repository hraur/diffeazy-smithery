package org.diffeazy.experiments.sampledata;

public class Visit {
    private String url;
    private int timestamp;

    public Visit(String url, int timestamp) {
        this.url = url;
        this.timestamp = timestamp;
    }

    public String getUrl() {
        return url;
    }

    public int getTimestamp() {
        return timestamp;
    }
}
