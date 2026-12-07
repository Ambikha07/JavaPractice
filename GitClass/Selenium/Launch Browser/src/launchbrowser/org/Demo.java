
package launchbrowser.org;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Demo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.amazon.com/");
            driver.manage().window().maximize();

            JavascriptExecutor js = (JavascriptExecutor) driver;

            WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

            // Locate the Cats image
            WebElement cat = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//img[@alt='Cats']")
                )
            );

            // Scroll to the Cats image
            js.executeScript(
                "arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                cat
            );

            Thread.sleep(2000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
