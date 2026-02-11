package com.omrbranch.manager;

import com.omrbranch.pages.ExploreHotelPage;
import com.omrbranch.pages.LoginPage;

public class PageObjectManager {
  private LoginPage loginPage;
  private ExploreHotelPage exploreHotelPage;

  public LoginPage getLoginPage() {
    if (loginPage == null) {
      loginPage = new LoginPage();
    }
    return loginPage;
  }

  public ExploreHotelPage getExploreHotelPage() {
    if (exploreHotelPage == null) {
      exploreHotelPage = new ExploreHotelPage();
    }
    return exploreHotelPage;
  }

}
