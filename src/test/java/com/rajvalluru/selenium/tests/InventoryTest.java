package com.rajvalluru.selenium.tests;

import static org.testng.Assert.assertEquals;

import com.rajvalluru.selenium.base.BaseTest;
import com.rajvalluru.selenium.pages.InventoryPage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @Test
    public void sortingByPriceLowToHighOrdersAscending() {
        InventoryPage inventory = loginAsStandardUser().sortBy("lohi");
        List<Double> prices = inventory.prices();
        List<Double> expected = new ArrayList<>(prices);
        Collections.sort(expected);
        assertEquals(prices, expected);
    }

    @Test
    public void addingAnItemUpdatesTheCartBadge() {
        InventoryPage inventory = loginAsStandardUser().addToCart("sauce-labs-backpack");
        assertEquals(inventory.cartCount(), "1");
    }
}
