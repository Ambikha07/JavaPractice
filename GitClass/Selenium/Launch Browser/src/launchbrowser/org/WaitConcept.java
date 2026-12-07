package launchbrowser.org;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitConcept {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.train2tech.com/alert");
	//driver.manage().timeouts().implicitlyWait(Duration.ofDays(2)); 
	//Implicit wait should use only for find element or find elements
	WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement until = w.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='Show Alert']")));
	until.click();
	Alert a=driver.switchTo().alert();
	a.accept();
	Thread.sleep(2000);
	driver.close();
}
}
