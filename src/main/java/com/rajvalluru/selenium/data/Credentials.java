package com.rajvalluru.selenium.data;

/** Public demo credentials published by the SauceDemo site. */
public record Credentials(String username, String password) {

    public static final Credentials STANDARD = new Credentials("standard_user", "secret_sauce");
    public static final Credentials LOCKED_OUT = new Credentials("locked_out_user", "secret_sauce");
}
