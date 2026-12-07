package launchbrowser.org;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {

	public static void main(String[]args) {
	//Initialize the webdriver
	 WebDriver driver = new ChromeDriver();	
	//Launch the facebook
	 driver.get("https://www.facebook.com/");
	//get Title
	 String title1=driver.getTitle();
	 System.out.println(title1);
	 //Launch the youtube
	 driver.get("https://www.youtube.com/");
	 String title2=driver.getTitle();
	 System.out.println(title2);
	 //Launch the gmail
	 driver.get("https://workspace.google.com/intl/en-US/gmail/");
	 String title3=driver.getTitle();
	 System.out.println(title3);
	 driver.close();
	}
}
