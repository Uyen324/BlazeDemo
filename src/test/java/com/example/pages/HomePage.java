package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final String url = "http://blazedemo.com";

    // Locators
    private final By departureDropdown = By.name("fromPort");
    private final By destinationDropdown = By.name("toPort");
    private final By findFlightsButton = By.xpath("//input[@value='Find Flights']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo() {
        driver.get(url);
    }

    public void selectDepartureCity(String city) {
        selectByVisibleText(departureDropdown, city);
    }

    public void selectDestinationCity(String city) {
        selectByVisibleText(destinationDropdown, city);
    }

    public void clickFindFlights() {
        click(findFlightsButton);
    }
}
