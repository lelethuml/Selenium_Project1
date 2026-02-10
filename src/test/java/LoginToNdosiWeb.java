import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginToNdosiWeb {

    WebDriver driver;
    @Test
    public void loginWithValidCredentials(){

        driver = new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        driver.findElement(By.id("login-email")).sendKeys("lelethumlinjana99@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("Password@1");
        driver.findElement(By.id("login-submit")).click();
        //driver.findElement(By.xpath("driver.findElement(By.id(\"login-submit\")).click();")).isDisplayed();




       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement welcomeText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Welcome back')]")
                )
        );

        Assert.assertTrue(
                welcomeText.isDisplayed(),
                "Login failed: Welcome back message not visible"
        );

        // 7️⃣ Close browser
        driver.quit();

    }


}
