package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class LoginPage extends BaseClass {
  public LoginPage() {
    PageFactory.initElements(driver, this);
  }

  @FindBy(id = "email")
  private WebElement txtuserName;

  @FindBy(id = "pass")
  private WebElement txtPassword;

  @FindBy(xpath = "//button[@value='login']")
  private WebElement btnLogin;

  public WebElement getTxtuserName() {
    return txtuserName;
  }

  public WebElement getTxtPassword() {
    return txtPassword;
  }

  public WebElement getBtnLogin() {
    return btnLogin;
  }

  public void login(String userName, String password) {
    elementSendKeys(txtuserName, userName);
    elementSendKeys(txtPassword, password);
    elementClick(btnLogin);
  }

}
