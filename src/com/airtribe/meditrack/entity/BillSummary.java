package com.airtribe.meditrack.entity;

public final class BillSummary {
    private final double total;

    public BillSummary(double total) {
        this.total = total;
    }

    public double getTotal() { return total; }
}