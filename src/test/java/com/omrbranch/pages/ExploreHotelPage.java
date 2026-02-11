package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BaseClass;

public class ExploreHotelPage extends BaseClass {
  public ExploreHotelPage() {
    PageFactory.initElements(driver, this);
  }

  @FindBy(xpath = "//a[@data-testid='username']")
  private WebElement textLoginMessage;

  public WebElement getTextLoginMessage() {
    return textLoginMessage;
  }

  public String getLoginSuccessMessageText() {
    String elementGetText = elementGetText(textLoginMessage);
    return elementGetText;
  }

}
