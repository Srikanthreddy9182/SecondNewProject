package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.DriverManager;

import java.time.Duration;

public class AddHoliday {
    WebDriver driver;

    @Given("User is on dashboard page")
    public void user_is_on_dashboard_page() {
        driver = DriverManager.getDriver();
        System.out.println("By default will move to dashboard after login");
    }
    @When("User enters holiday details")
    public void user_enters_holiday_details() {
        driver.findElement(By.xpath("//button[text()='Add Holidays']")).click();
        driver.findElement(By.name("event")).sendKeys("erfte");
        driver.findElement(By.name("date")).sendKeys("14-01-2026");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
    @Then("Holiday should be added")
    public void holiday_should_be_added() {
        //WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//p[@class='holiday-name' and text()='erfte']")));
        //Assert.assertTrue(driver.getPageSource().contains("Holiday Added Successfully"));
    }
}
