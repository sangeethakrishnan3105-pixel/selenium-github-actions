package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleTest {

    @Test
    public void testGoogleTitle() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in");
	driver.manage().window().maximize();

        String title = driver.getTitle();
        System.out.println("Title: " + title);

        Assert.assertTrue(title.contains("Amazon"));

        driver.quit();
    }
}