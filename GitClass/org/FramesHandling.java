package launchbrowser.org;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesHandling {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.leafground.com/frame.xhtml");
	driver.switchTo().frame(0);
	driver.findElement(By.id("Click")).click();
	Thread.sleep(3000);
	driver.switchTo().defaultContent();
	driver.switchTo().frame(1);
	//Find the text
	WebElement text1=driver.findElement(By.id("Click"));
	String text2=text1.getText();
	System.out.println("The text written in the page is:"+text2);
	Thread.sleep(3000);
	driver.switchTo().defaultContent();
	driver.switchTo().frame(2);
	driver.switchTo().frame(0);
	driver.findElement(By.id("Click")).click();
	Thread.sleep(3000);
	driver.switchTo().parentFrame();
	driver.switchTo().defaultContent();
	//no.of frames:
	List<WebElement> count1=driver.findElements(By.tagName("iframe"));
	int count2=count1.size();
	System.out.println("The number of frames in the page is:"+count2);
	driver.close();
}
}
