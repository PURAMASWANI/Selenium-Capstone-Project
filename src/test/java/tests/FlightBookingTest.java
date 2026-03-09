package tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.FlightsPage;
import pages.PurchasePage;
import pages.ConfirmationPage;
import utils.BaseClass;

public class FlightBookingTest extends BaseClass {

    HomePage home;
    FlightsPage flights;
    PurchasePage purchase;
    ConfirmationPage confirm;

    @BeforeMethod
    public void setup() {

        setupBrowser();

        home = new HomePage(driver);
        flights = new FlightsPage(driver);
        purchase = new PurchasePage(driver);
        confirm = new ConfirmationPage(driver);

    }

    @Test
    public void bookFlightTest() {

        home.selectDeparture("Boston");
        home.selectDestination("London");

        home.clickFindFlights();

        flights.selectFlight();

        purchase.enterDetails();
        purchase.purchaseFlight();

        String msg = confirm.getMessage();

        Assert.assertEquals(msg, "Thank you for your purchase today!");

    }

    @AfterMethod
    public void teardown() {

        closeBrowser();

    }

}