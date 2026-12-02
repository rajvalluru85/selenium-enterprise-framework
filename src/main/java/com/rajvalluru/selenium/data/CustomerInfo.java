package com.rajvalluru.selenium.data;

public record CustomerInfo(String firstName, String lastName, String postalCode) {

    public static final CustomerInfo DEFAULT = new CustomerInfo("Ada", "Lovelace", "500001");
}
