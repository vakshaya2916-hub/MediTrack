package com.airtribe.meditrack.strategy;

public class InsuranceBilling implements BillingStrategy {
    public double calculate(double base) {
        return base * 0.5;
    }
}