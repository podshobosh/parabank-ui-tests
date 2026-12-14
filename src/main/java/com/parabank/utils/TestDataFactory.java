package com.parabank.utils;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import com.parabank.models.Customer;

public final class TestDataFactory {
    private TestDataFactory() {
    }

    public static Customer validRetailBankingCustomer() {

        return new Customer(
                "Jordan",
                "Taylor",
                "100 Market Street",
                "Arlington",
                "VA",
                "22201",
                "703555" + ThreadLocalRandom.current().nextInt(1000, 1000),
                "123" + ThreadLocalRandom.current().nextInt(100000, 1000000),
                uniqueUsername(),
                "Test@1234");
    }

    public static String uniqueUsername() {
        return "pb_" + UUID.randomUUID().toString().substring(0, 8);
    }
}
