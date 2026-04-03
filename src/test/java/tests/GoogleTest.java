package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GoogleTest {

    @Test
    public void testGoogleTitle() {

        // ✅ Setup driver (correct place)
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = getChromeOptions();
        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.amazon.in");

        String title = driver.getTitle();
        System.out.println("Title: " + title);
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // Assert.assertTrue(title.contains("Amazon"));

        driver.quit();
    }

    // 🔥 Only browser config here
    private ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        return options;
    }
}