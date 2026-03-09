package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    By name = By.id("inputName");
    By address = By.id("address");
    By city = By.id("city");
    By state = By.id("state");
    By zip = By.id("zipCode");

    By cardType = By.id("cardType");
    By cardNumber = By.id("creditCardNumber");

    By purchase = By.xpath("//input[@value='Purchase Flight']");

    public void enterDetails() {

        driver.findElement(name).sendKeys("John Doe");
        driver.findElement(address).sendKeys("New Street");
        driver.findElement(city).sendKeys("New York");
        driver.findElement(state).sendKeys("NY");
        driver.findElement(zip).sendKeys("10001");

        driver.findElement(cardNumber).sendKeys("123456789");

    }

    public void purchaseFlight() {

        driver.findElement(purchase).click();

    }

}