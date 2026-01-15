package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;
import java.util.List;

public class ApplyLeave {
    WebDriver driver;
    WebDriverWait wait;

    @Given("User is on leave Management page")
    public void user_is_on_leave_management_page() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.findElement(By.xpath("(//a[@class='remove-line-nav-item'])[3]")).click();
        driver.findElement(By.xpath("//button[text()='Apply Leave']")).click();
        driver.findElement(By.xpath("(//button[text()='Ok'])[2]")).click();
    }
    @When("User enter Leave details")
    public void user_enter_leave_details() throws InterruptedException {
        driver.findElement(By.id("fromDate")).sendKeys("14-01-2026");
        driver.findElement(By.id("toDate")).sendKeys("16-01-2026");
        driver.findElement(By.name("subject")).sendKeys("LEAVE REQUEST");
        driver.findElement(By.name("reason")).sendKeys("Going home town");
        driver.findElement(By.xpath("(//input[@type='radio'])[2]")).click();

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("select[name='lead'] option"), 0));

        WebElement dropdown = driver.findElement(By.name("lead"));
        Select lead = new Select(dropdown);

        List<WebElement> options = lead.getOptions();
        System.out.println("Number of options: " + options.size());
        for(int i = 0; i < options.size(); i++) {
            System.out.println("Option " + i + ": '" + options.get(i).getText().trim() + "'");
        }

        if (options.size() > 0) {
            lead.selectByIndex(0);
            System.out.println("Selected option: " + options.get(0).getText().trim());
        } else {
            throw new RuntimeException("No options loaded in dropdown");
        }


        Thread.sleep(9000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();

    }
    @Then("User should be apply leave")
    public void user_should_be_apply_leave() {

    }
}
