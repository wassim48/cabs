package com.cabs.cabs.dto;

public class CountResponse {
    private String label;
    private long count;

    public CountResponse(String label, long count) {
        this.label = label;
        this.count = count;
    }

    public String getLabel() { return label; }
    public long getCount() { return count; }
}
