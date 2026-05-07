package web.service;

import java.io.File;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Selenium functional tests for login.html from testing team point of view.
 *
 * Important:
 * 1. Run MyServer.java before running these tests.
 * 2. Make sure ChromeDriver path is correct.
 * 3. Make sure login.html is inside the pages folder.
 */
public class LoginServiceTest {

    private WebDriver driver;

    @Before
    public void setUp() {

        /*
         * IMPORTANT:
         * Change this ChromeDriver path based on your system.
         *
         * For Mac with Homebrew, first try:
         * /opt/homebrew/bin/chromedriver
         *
         * For Intel Mac, it might be:
         * /usr/local/bin/chromedriver
         *
         * For Ubuntu, it might be:
         * /home/aruj/chromedriver-linux64/chromedriver
         */
        System.setProperty("webdriver.chrome.driver", "/Users/rahulsheoran/Downloads/chromedriver-mac-x64/chromedriver");

        driver = new ChromeDriver();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private String getLoginHtmlPath() {
        File loginFile = new File("/Users/rahulsheoran/Desktop/7.1P-resources/pages/login.html");
        return loginFile.toURI().toString();
    }

    private String performLogin(String username, String password, String dob) {
        driver.navigate().to(getLoginHtmlPath());
        sleep(1);

        WebElement usernameElement = driver.findElement(By.id("username"));
        usernameElement.clear();
        usernameElement.sendKeys(username);

        WebElement passwordElement = driver.findElement(By.id("passwd"));
        passwordElement.clear();
        passwordElement.sendKeys(password);

        WebElement dobElement = driver.findElement(By.id("dob"));

        /*
         * Date input fields can be unreliable with sendKeys(),
         * so JavaScript is used to set the yyyy-mm-dd value directly.
         */
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", dobElement, dob);

        WebElement submitButton = driver.findElement(By.cssSelector("[type=submit]"));
        submitButton.submit();

        sleep(2);

        return driver.getTitle();
    }

    @Test
    public void testLoginSuccessWithValidCredentials() {
        String title = performLogin("ahsan", "ahsan_pass", "2000-01-01");
        Assert.assertEquals("success", title);
    }

    @Test
    public void testLoginFailWithWrongUsername() {
        String title = performLogin("wrong_user", "ahsan_pass", "2000-01-01");
        Assert.assertEquals("fail", title);
    }

    @Test
    public void testLoginFailWithWrongPassword() {
        String title = performLogin("ahsan", "wrong_pass", "2000-01-01");
        Assert.assertEquals("fail", title);
    }

    @Test
    public void testLoginFailWithWrongDob() {
        String title = performLogin("ahsan", "ahsan_pass", "1999-12-31");
        Assert.assertEquals("fail", title);
    }

    @Test
    public void testLoginFailWithAllFieldsEmpty() {
        String title = performLogin("", "", "");
        Assert.assertEquals("fail", title);
    }
}