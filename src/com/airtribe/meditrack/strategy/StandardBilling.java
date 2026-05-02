package com.airtribe.meditrack.strategy;

import com.airtribe.meditrack.constants.Constants;

public class StandardBilling implements BillingStrategy {
    public double calculate(double base) {
        return base + base * Constants.TAX_RATE;
    }
}