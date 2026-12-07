package launchbrowser.org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
public static void main(String[]args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	WebElement username=driver.findElement(By.id("username"));
	username.sendKeys("student");
	String title= driver.getTitle();
	System.out.println(title);
	//System.out.println(username);
	WebElement password=driver.findElement(By.id("password"));
	password.sendKeys("Password123");
	WebElement header=driver.findElement(By.tagName("header"));
	System.out.println(header);
	WebElement login=driver.findElement(By.id("submit"));	
	login.click();
	System.out.println("Logged in successfully");
	driver.close();
}
}