package org.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RegisterTest {
    WebDriver  driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
    }

    @Test
            (priority = 1)
    public void testRegister() {
        driver.get("https://hoctotlamhay.vn/register");
        driver.findElement(By.id("name")).sendKeys("Bach");
        driver.findElement(By.id("user_email")).sendKeys("Bachlxth02561@gmail.com");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.linkText("Đăng ký")).click();
        System.out.println("Dang ky thanh cong ");
    }

    @Test
            (priority = 2)
    public void testLogin() {
        driver.get("https://hoctotlamhay.vn/login");
        driver.findElement(By.id("user_email")).sendKeys("Bachlxth02561@gmail.com");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.linkText("Đăng nhập")).click();
        System.out.println("Dang nhap thanh cong");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
