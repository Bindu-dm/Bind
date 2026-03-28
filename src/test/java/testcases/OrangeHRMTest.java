package testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class OrangeHRMTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @Test
    public void testLogin() {

        // Enter Username
        driver.findElement(By.name("username")).sendKeys("Admin");

        // Enter Password
        driver.findElement(By.name("password")).sendKeys("admin123");

        // Click Login
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // Validate Dashboard
        boolean status = driver.findElement(By.xpath("//h6[text()='Dashboard']")).isDisplayed();

        Assert.assertTrue(status, "Login Failed"); //login failed is a message 
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}