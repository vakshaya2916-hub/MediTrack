package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Payable;
import com.airtribe.meditrack.strategy.BillingStrategy;

public class Bill implements Payable {

    private BillingStrategy strategy;
    private double amount;

    public Bill(BillingStrategy strategy, double amount) {
        this.strategy = strategy;
        this.amount = amount;
    }

    @Override
    public double calculate() {
        return strategy.calculate(amount);
    }
}
