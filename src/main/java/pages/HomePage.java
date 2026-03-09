package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By departure = By.name("fromPort");
    By destination = By.name("toPort");
    By findFlights = By.xpath("//input[@value='Find Flights']");

    public void selectDeparture(String dep) {

        driver.findElement(departure).sendKeys(dep);

    }

    public void selectDestination(String dest) {

        driver.findElement(destination).sendKeys(dest);

    }

    public void clickFindFlights() {

        driver.findElement(findFlights).click();

    }

}