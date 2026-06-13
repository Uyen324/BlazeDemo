package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage extends BasePage {
    private final String url = "http://blazedemo.com/purchase.php";

    // Locators
    private final By nameInput = By.id("inputName");
    private final By addressInput = By.id("address");
    private final By cityInput = By.id("city");
    private final By stateInput = By.id("state");
    private final By zipCodeInput = By.id("zipCode");
    private final By cardTypeDropdown = By.id("cardType");
    private final By cardNumberInput = By.id("creditCardNumber");
    private final By cardMonthInput = By.id("creditCardMonth");
    private final By cardYearInput = By.id("creditCardYear");
    private final By nameOnCardInput = By.id("nameOnCard");
    private final By purchaseButton = By.xpath("//input[@value='Purchase Flight']");
    private final By formHeader = By.tagName("h2");

    public PurchasePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToDirectly() {
        driver.get(url);
    }

    public String getFormHeaderText() {
        return readText(formHeader);
    }

    public void fillPassengerDetails(String name, String address, String city, String state, String zip) {
        writeText(nameInput, name);
        writeText(addressInput, address);
        writeText(cityInput, city);
        writeText(stateInput, state);
        writeText(zipCodeInput, zip);
    }

    public void fillCardDetails(String cardType, String cardNumber, String cardMonth, String cardYear, String nameOnCard) {
        selectByVisibleText(cardTypeDropdown, cardType);
        writeText(cardNumberInput, cardNumber);
        writeText(cardMonthInput, cardMonth);
        writeText(cardYearInput, cardYear);
        writeText(nameOnCardInput, nameOnCard);
    }

    public void clickPurchaseFlight() {
        click(purchaseButton);
    }
}
