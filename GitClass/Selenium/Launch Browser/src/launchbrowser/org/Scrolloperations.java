package launchbrowser.org;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolloperations {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.bigbasket.com/");
	driver.manage().window().maximize();
	//JavascriptExecutor
	//Interface - we cant create object for interface
	//Typecasting - It is used to convert lower interface to higher interface
	JavascriptExecutor js = (JavascriptExecutor)driver ;
	js.executeScript("window.scroll(0,2000)");
	js.executeScript("window.scroll(0,-2000)");
	
	//To fully scroll
	js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	//js.executeScript("window.scroll(0,0)");
	
	//Scroll upto particular element:
	//Actions a = new Actions(driver);
	WebElement drinks = driver.findElement(By.xpath("//img[@alt='hp_bev_m_soft-drinks-&-more_480_250923.jpg']"));
	//a.click(drinks).perform();;

	js.executeScript("arguments[0].scrollIntoView(true)",drinks);
	//js.executeScript("arguments[0].scrollIntoView(false)", drinks);
	//js.executeScript("history.go(0)");
	//js.executeScript("arguments[0].click()",drinks);
	driver.close();
}

}
