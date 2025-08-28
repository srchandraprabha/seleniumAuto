package com.example.tests;

import com.example.base.BaseTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        test = extent.createTest("Valid Login Test");

        driver.get("https://the-internet.herokuapp.com/login");
        test.log(Status.INFO, "Navigated to login page");

        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        test.log(Status.INFO, "Entered credentials and submitted");

        // ✅ Use explicit wait for the flash message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement messageElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
        );

        String message = messageElement.getText();
        test.log(Status.INFO, "Login message: " + message);

        Assert.assertTrue(message.contains("You logged into a secure area!"),
                "Expected success message not found!");
        test.pass("Login successful and validated");
    }
}
