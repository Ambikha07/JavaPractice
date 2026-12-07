package launchbrowser.org;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateBroswer {
public static void main(String[]args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	//navigate to facebook
	driver.navigate().to("https://www.facebook.com/");
	//navigate to youtube
	driver.navigate().to("https://www.youtube.com/");
	//navigate to gmail
	driver.navigate().to("https://workspace.google.com/intl/en-US/gmail/");
	//navigate to Instagram
	driver.navigate().to("https://www.instagram.com/?flo=true");
	driver.navigate().back();
	System.out.println("Successfully back to gmail ");
	driver.navigate().back();
	System.out.println("Successfully back to youtube ");
	driver.navigate().back();
	System.out.println("Successfully back to facebook ");
	driver.navigate().forward();
	System.out.println("Successfully Forward to youtube ");
	driver.navigate().forward();
	System.out.println("Successfully Forward to gmail ");
	driver.navigate().forward();
	System.out.println("Successfully Forward to Instagram ");
	//Change window size
	Dimension d = new Dimension(300,500);
	driver.manage().window().setSize(d);
	System.out.println("Window Dimension changed successfully");
	Thread.sleep(5000);
	//Change window position
	Point p = new Point(400,500);
	driver.manage().window().setPosition(p);
	System.out.println("Window position changed successfully");
}
}
