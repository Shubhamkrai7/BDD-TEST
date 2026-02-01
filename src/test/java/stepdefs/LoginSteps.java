package stepdefs;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.DriverFactory;
import org.testng.Assert;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("user is on login page")
    public void openLoginPage() {
        DriverFactory.getDriver().get("https://example.com/login");
    }

    @When("user enters username {string} and password {string}")
    public void login(String user, String pass) {
        loginPage.login(user, pass);
    }

    @Then("user should see dashboard")
    public void validateDashboard() {
        Assert.assertTrue(
                DriverFactory.getDriver().getTitle().contains("Dashboard")
        );
    }
}
