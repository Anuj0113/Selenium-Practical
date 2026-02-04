package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CssLocator {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        //Username
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[name='username']")))
            .sendKeys("Admin");

        //Password
        driver.findElement(By.cssSelector("input[name='password']"))
              .sendKeys("admin123");

        //Login 
        driver.findElement(By.cssSelector("button[type='submit']"))
              .click();
    }
}
