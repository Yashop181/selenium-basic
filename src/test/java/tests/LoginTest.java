package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

    @Test
    public void testGoogle() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.google.com");
        //csok
        // 🔍 Find search box and type
        driver.findElement(By.xpath("//textarea[@name='q']"))
              .sendKeys("Selenium WebDriver" + Keys.ENTER);


        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}