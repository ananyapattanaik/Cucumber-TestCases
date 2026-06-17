package stepDefination;

import org.junit.Assert;
import org.openqa.selenium.By;
import io.cucumber.java.en.*;

public class InvalidPassword {

    @When("Enter valid username and invalid password")
    public void enter_valid_username_and_invalid_password() {

        testcasedefinesteps.driver.findElement(By.id("username"))
                .sendKeys("student");

        testcasedefinesteps.driver.findElement(By.id("password"))
                .sendKeys("WrongPassword");
    }

    @Then("Verify error message text is {string}")
    public void verify_error_message_text_is(String string) {

        String actualMsg = testcasedefinesteps.driver
                .findElement(By.id("error"))
                .getText();

        Assert.assertEquals("Your password is invalid!", actualMsg);

        System.out.println("Correct Msg Displayed");
        System.out.println(actualMsg);
    }
}