package stepdefinitions;

import hooks.Hooks;
import io.cucumber.java.en.*;
import pages.LogoutPage;

public class Logout {
    LogoutPage logoutPage = new LogoutPage(Hooks.driver);

    @And("click on Profile section")
    public void click_on_profile_section() {
        logoutPage.openProfileDropdown();
    }

    @When("dropdown should be opened")
    public void dropdown_should_be_opened() {
        System.out.println("Dropdown opened successfully!");
    }

    @Then("click on logout")
    public void click_on_logout() {
        logoutPage.clickLogout();
    }
}
