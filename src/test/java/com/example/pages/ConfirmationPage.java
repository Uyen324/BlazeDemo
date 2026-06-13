package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage extends BasePage {

    // Locators
    private final By confirmationHeader = By.tagName("h1");
    private final By idRow = By.xpath("//td[text()='Id']/following-sibling::td");

    public ConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public String getConfirmationHeader() {
        return readText(confirmationHeader);
    }

    public String getConfirmationId() {
        return readText(idRow);
    }

    public boolean isConfirmationIdDisplayed() {
        return isDisplayed(idRow) && !getConfirmationId().isEmpty();
    }
}
