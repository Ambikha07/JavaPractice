package launchbrowser.org;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import jodd.io.FileUtil;
//Notes: After download and paste the jar file inside the library, we have to right click the jar and give 
//"Build path" then "Add to path".Only then it will visible in referenced libraries
public class ScreenShot {
public static void main(String[] args) throws IOException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	driver.manage().window().maximize();
	driver.findElement(By.id("username")).sendKeys("Atchu");
	driver.findElement(By.id("password")).sendKeys("Ambi");
	//Type casting to take screenshot
	TakesScreenshot ts = (TakesScreenshot)driver;
	File f = ts.getScreenshotAs(OutputType.FILE);
	FileUtil.copyFile(f,new File("C:\\Users\\ambik\\OneDrive\\Pictures\\Screenshots\\newfile.png"));
	System.out.println("Screenshot taken Successfully");
	driver.close();
	
	
}
}
