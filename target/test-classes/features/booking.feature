# language: en
Feature: Flight Booking on BlazeDemo
  As a customer
  I want to search and book flights on BlazeDemo
  So that I can purchase my travel tickets online

  Scenario: Successfully booking a flight (Happy Case)
    Given User is on the BlazeDemo home page
    When User chooses departure city "Paris" and destination city "London"
    And User clicks Find Flights button
    Then User should be redirected to the Reserve page showing flights from "Paris" to "London"
    When User chooses the first flight
    Then User should see the Purchase page
    When User enters passenger details: Name "John Doe", Address "123 Main St", City "New York", State "NY", Zip "10001"
    And User enters credit card details: Card Type "Visa", Number "1234567890123456", Month "11", Year "2028", Name on Card "John Doe"
    And User clicks Purchase Flight button
    Then User should see confirmation header "Thank you for your purchase today!"
    And A valid confirmation ID should be displayed

  Scenario: Direct access to Reserve page without search parameters (Invalid Case)
    Given User navigates directly to the Reserve page URL
    Then User should see the Reserve page with empty departure and destination cities in the header


  Scenario: Direct access to Purchase page without flight selection (Invalid Case)
    Given User navigates directly to the Purchase page URL
    Then User should see the Purchase page with empty or default reservation details
