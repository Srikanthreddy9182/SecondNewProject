package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.junit.runner.RunWith;
import org.testng.annotations.AfterClass;
import utils.EmailSender;
import utils.EmailSenderExtentReport;


@CucumberOptions(
        features = "D:\\AUTOMATION\\NewProject\\src\\test\\Features\\URBUDDI.feature", // relative path is preferred
        glue = {"stepDefinition"},
        //tags = "@login", // optional
        plugin = {
                "pretty",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Cucumber7 + Allure
                //"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" // optional ExtentReports
        },
        monochrome = true,
        dryRun = false
)

public class TestRunner extends AbstractTestNGCucumberTests {
        @AfterClass
        public static void sendMail() {
                EmailSenderExtentReport.sendReport();
                System.out.println("email sent successfully");
        }
}
