package com.omrbranch.hooks;

import java.io.FileNotFoundException;
import java.io.IOException;

import com.omrbranch.utility.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class HooksClass extends BaseClass {

  @Before
  public void beforeScenario() throws FileNotFoundException, IOException {
    browserLaunch(getPropertyFileValue("browserType"));
    enterApplnUrl(getPropertyFileValue("url"));
    maximizeWindow();
    implicitWait();
  }

  @After
  public void afterScenario(Scenario scenario) {
    if (scenario.isFailed()) {

      scenario.attach(screenshot(), "images/png", "failed Scenario");
    }

  }
}