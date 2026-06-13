package com.example.steps;

import com.example.driver.DriverManager;
import com.example.pages.ConfirmationPage;
import com.example.pages.HomePage;
import com.example.pages.PurchasePage;
import com.example.pages.ReservePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BookingSteps {
    private HomePage homePage;
    private ReservePage reservePage;
    private PurchasePage purchasePage;
    private ConfirmationPage confirmationPage;

    public BookingSteps() {
        homePage = new HomePage(DriverManager.getDriver());
        reservePage = new ReservePage(DriverManager.getDriver());
        purchasePage = new PurchasePage(DriverManager.getDriver());
        confirmationPage = new ConfirmationPage(DriverManager.getDriver());
    }

    @Given("User is on the BlazeDemo home page")
    public void userIsOnTheBlazeDemoHomePage() {
        homePage.navigateTo();
    }

    @When("User chooses departure city {string} and destination city {string}")
    public void userChoosesDepartureCityAndDestinationCity(String departure, String destination) {
        homePage.selectDepartureCity(departure);
        homePage.selectDestinationCity(destination);
    }

    @And("User clicks Find Flights button")
    public void userClicksFindFlightsButton() {
        homePage.clickFindFlights();
    }

    @Then("User should be redirected to the Reserve page showing flights from {string} to {string}")
    public void userShouldBeRedirectedToTheReservePageShowingFlightsFromTo(String departure, String destination) {
        String expectedHeader = "Flights from " + departure + " to " + destination + ":";
        String actualHeader = reservePage.getHeaderText();
        Assert.assertTrue(actualHeader.contains(expectedHeader), 
                "Expected header to contain: " + expectedHeader + " but was: " + actualHeader);
    }

    @When("User chooses the first flight")
    public void userChoosesTheFirstFlight() {
        reservePage.chooseFirstFlight();
    }

    @Then("User should see the Purchase page")
    public void userShouldSeeThePurchasePage() {
        Assert.assertTrue(purchasePage.getCurrentUrl().contains("purchase"), 
                "Expected URL to contain 'purchase' but was: " + purchasePage.getCurrentUrl());
    }

    @When("User enters passenger details: Name {string}, Address {string}, City {string}, State {string}, Zip {string}")
    public void userEntersPassengerDetailsNameAddressCityStateZip(String name, String address, String city, String state, String zip) {
        purchasePage.fillPassengerDetails(name, address, city, state, zip);
    }

    @And("User enters credit card details: Card Type {string}, Number {string}, Month {string}, Year {string}, Name on Card {string}")
    public void userEntersCreditCardDetailsCardTypeNumberMonthYearNameOnCard(String cardType, String cardNumber, String cardMonth, String cardYear, String nameOnCard) {
        purchasePage.fillCardDetails(cardType, cardNumber, cardMonth, cardYear, nameOnCard);
    }

    @And("User clicks Purchase Flight button")
    public void userClicksPurchaseFlightButton() {
        purchasePage.clickPurchaseFlight();
    }

    @Then("User should see confirmation header {string}")
    public void userShouldSeeConfirmationHeader(String expectedHeader) {
        String actualHeader = confirmationPage.getConfirmationHeader();
        Assert.assertEquals(actualHeader, expectedHeader, 
                "Expected header: " + expectedHeader + " but was: " + actualHeader);
    }

    @And("A valid confirmation ID should be displayed")
    public void aValidConfirmationIDShouldBeDisplayed() {
        Assert.assertTrue(confirmationPage.isConfirmationIdDisplayed(), "Confirmation ID was not displayed on confirmation page!");
    }

    @Given("User navigates directly to the Reserve page URL")
    public void userNavigatesDirectlyToTheReservePageURL() {
        reservePage.navigateToDirectly();
    }

    @Then("User should see the Reserve page with empty departure and destination cities in the header")
    public void userShouldSeeTheReservePageWithEmptyDepartureAndDestinationCitiesInTheHeader() {
        String expectedHeader = "Flights from to :";
        String actualHeader = reservePage.getHeaderText();
        Assert.assertTrue(actualHeader.contains(expectedHeader), 
                "Expected header to contain: '" + expectedHeader + "' but was: '" + actualHeader + "'");
    }

    @Given("User navigates directly to the Purchase page URL")
    public void userNavigatesDirectlyToThePurchasePageURL() {
        purchasePage.navigateToDirectly();
    }

    @Then("User should see the Purchase page with empty or default reservation details")
    public void userShouldSeeThePurchasePageWithEmptyOrDefaultReservationDetails() {
        String headerText = purchasePage.getFormHeaderText();
        Assert.assertTrue(headerText.contains("has been reserved."), 
                "Expected header text to indicate a reservation state but was: " + headerText);
    }
}
