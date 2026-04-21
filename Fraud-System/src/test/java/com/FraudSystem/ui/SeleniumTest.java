package com.FraudSystem.ui;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

public class SeleniumTest {

    @Test
    void testLoginAndTransaction() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:3000");

        // Login
        WebElement username = driver.findElement(By.id("Username"));
        WebElement password = driver.findElement(By.id("Password"));

        username.sendKeys("Daksha");
        password.sendKeys("123");

        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Thread.sleep(2000); // wait for dashboard

        // Add Transaction
        WebElement amount = driver.findElement(By.id("Amount"));
        amount.sendKeys("60000");

        driver.findElement(By.xpath("//button[text()='Add Transaction']")).click();

        Thread.sleep(2000);

        // Check if status appears
        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("SUSPICIOUS"));

        driver.quit();
    }
    @Test
    void testInvalidLogin() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:3000");

        WebElement username = driver.findElement(By.id("Username"));
        WebElement password = driver.findElement(By.id("Password"));

        username.sendKeys("WrongUser");
        password.sendKeys("WrongPass");

        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Thread.sleep(2000);

        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("Invalid credentials"));

        driver.quit();
    }
    @Test
    void testNormalTransaction() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:3000");

        // Login
        driver.findElement(By.id("Username")).sendKeys("Daksha");
        driver.findElement(By.id("Password")).sendKeys("123");
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Thread.sleep(2000);

        // Add Transaction
        driver.findElement(By.id("Amount")).sendKeys("500");
        driver.findElement(By.xpath("//button[text()='Add Transaction']")).click();

        Thread.sleep(2000);

        String pageSource = driver.getPageSource();
        assertTrue(pageSource.contains("NORMAL"));

        driver.quit();
    }

}
