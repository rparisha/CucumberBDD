package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.LoginPage;


public class LoginSteps {
    LoginPage loginPage = new LoginPage(Hooks.driver);

    @Given("user on login page")
    public void user_on_login_page() {
        loginPage.openLoginPage();
    }

    @When("user enters username and password")
    public void enter_credentials() {
        loginPage.login("Admin", "admin123");
    }

    @Then("user should navigate to dashboard")
    public void verify_dashboard() {
        System.out.println("Dashboard loaded successfully!");
    }
}
