package com.airtribe.meditrack.factory;

import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.strategy.*;

public class BillFactory {

    public static Bill create(String type, double amount) {
        if ("INSURANCE".equals(type)) {
            return new Bill(new InsuranceBilling(), amount);
        }
        return new Bill(new StandardBilling(), amount);
    }
}