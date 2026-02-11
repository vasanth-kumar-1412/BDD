package com.omrbranch.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
  public static WebDriver driver;

  public static String getProjectPath() {
    return System.getProperty("user.dir");
  }

  public byte[] screenshot() {
    TakesScreenshot screenshot = (TakesScreenshot) driver;
    byte[] screenshotAs = screenshot.getScreenshotAs(OutputType.BYTES);
    return screenshotAs;
  }

  public static String getPropertyFileValue(String key) throws FileNotFoundException, IOException {
    Properties properties = new Properties();
    properties.load(new FileInputStream(getProjectPath() + "\\src\\test\\resources\\config\\Config.properties"));

    Object object = properties.get(key);
    String valueOf = String.valueOf(object);
    return valueOf;
  }

  public void browserLaunch(String browserType) {
    switch (browserType) {
    case "CHROME":
      driver = new ChromeDriver();
      break;
    case "FIREFOX":
      driver = new FirefoxDriver();
      break;
    case "EDGE":
      driver = new EdgeDriver();
      break;

    default:
      break;
    }
  }

  public void enterApplnUrl(String url) {
    driver.get(url);
  }

  public void maximizeWindow() {
    driver.manage().window().maximize();
  }

  public void implicitWait() {
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }

  public void elementSendKeys(WebElement element, String data) {
    element.sendKeys(data);
  }

  public void elementClick(WebElement elemen) {
    elemen.click();
  }

  public String elementGetText(WebElement elemen) {
    String text = elemen.getText();
    return text;
  }

  public void closeAllWindow() {
    driver.quit();
  }

}
