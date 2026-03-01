package com.omrbranch.stepdefinition;

import org.junit.Assert;

import com.omrbranch.manager.PageObjectManager;

import io.cucumber.java.en.*;

public class TC001_LoginStep {
  PageObjectManager pom = new PageObjectManager();

  //Login
  @Given("User is on the omr page")
  public void user_is_on_the_omr_page() {
  }

  @When("User login {string} and {string}")
  public void user_login_and(String userName, String password) {
    pom.getLoginPage().login(userName, password);
  }

  @Then("User should verify after login success message {string}")
  public void user_should_verify_after_login_success_message(String expLoginMessage) {
    String actLoginSuccessMessageText = pom.getExploreHotelPage().getLoginSuccessMessageText();
    Assert.assertEquals("verify after login", expLoginMessage, actLoginSuccessMessageText);
  }

}
