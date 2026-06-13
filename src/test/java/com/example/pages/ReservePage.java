package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage extends BasePage {
    private final String url = "http://blazedemo.com/reserve.php";

    // Locators
    private final By headerTitle = By.tagName("h3");
    private final By firstFlightButton = By.xpath("(//input[@value='Choose This Flight'])[1]");

    public ReservePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToDirectly() {
        driver.get(url);
    }

    public String getHeaderText() {
        return readText(headerTitle);
    }

    public void chooseFirstFlight() {
        click(firstFlightButton);
    }
}
