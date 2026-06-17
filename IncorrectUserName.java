package stepDefination;
import org.junit.Assert;
import org.openqa.selenium.By;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class IncorrectUserName {

    @When("Enter invalid username and valid password")
    public void enter_invalid_username_and_valid_password() {

        testcasedefinesteps.driver.findElement(By.id("username"))
                .sendKeys("incorrectUser");

        testcasedefinesteps.driver.findElement(By.id("password"))
                .sendKeys("Password123");
    }

    @Then("Verify error message is displayed")
    public void verify_error_message_is_displayed() {

        String actualMsg = testcasedefinesteps.driver
                .findElement(By.id("error"))
                .getText();

        Assert.assertEquals("Your username is invalid!", actualMsg);

        System.out.println("Correct Msg Displayed");
        System.out.println(actualMsg);
    }
}


