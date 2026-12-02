package com.rajvalluru.selenium.tests;

import static org.testng.Assert.assertEquals;

import com.rajvalluru.selenium.base.BaseTest;
import com.rajvalluru.selenium.data.CustomerInfo;
import com.rajvalluru.selenium.pages.CartPage;
import com.rajvalluru.selenium.pages.CheckoutPage;
import java.util.List;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void userCanCompleteAPurchaseEndToEnd() {
        CartPage cart = loginAsStandardUser().addToCart("sauce-labs-backpack").openCart();
        assertEquals(cart.itemNames(), List.of("Sauce Labs Backpack"));

        CheckoutPage checkout = cart.checkout().fillCustomerInfo(CustomerInfo.DEFAULT).finish();
        assertEquals(checkout.confirmation(), "Thank you for your order!");
    }
}
