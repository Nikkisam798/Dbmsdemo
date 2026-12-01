import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

import java.io.File;

public class screenshot {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/login");

            driver.findElement(By.id("username"))
                    .sendKeys("ammu123");

            driver.findElement(By.id("password"))
                    .sendKeys("wrong@123");

            driver.findElement(By.cssSelector("button[type='submit']"))
                    .click();

            WebElement error = driver.findElement(By.id("flash"));

            if (error.isDisplayed()) {
                System.out.println("Invalid credentials handled successfully!");
                System.out.println("Error Message: " + error.getText());
            } else {
                System.out.println("Error message not displayed!");
            }

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File dest = new File("InvalidLogin.png");

            FileHandler.copy(src, dest);

            System.out.println("Screenshot saved successfully!");

        } finally {
            driver.quit();
        }
    }
}