package launchbrowser.org;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Radiobutton {
public static void main(String[]args ) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.train2tech.com/dropdown");
	driver.manage().window().maximize();
	WebElement vehicle=driver.findElement(By.id("cars"));
	vehicle.click();
	Select s = new Select(vehicle);
	s.selectByValue("bmw");
	List<WebElement> li=s.getOptions();
	//To get the size of elements:
	int show=li.size();
	System.out.println(show);
	//To get the list of elements:
	for(int i=0;i<li.size();i++) {
	WebElement web=li.get(i);
	String details=web.getText();
	System.out.println(details);
	}
	//Select Animal:
	WebElement animal=driver.findElement(By.id("animals"));
	animal.click();
	Select s1=new Select(animal);
	s1.selectByVisibleText("Norwegian Ridgeback");
	Thread.sleep(2000);
	//Select Sports:
	WebElement sports=driver.findElement(By.id("sports"));
	sports.click();
	Select s2=new Select(sports);
	s2.selectByIndex(3);
	Thread.sleep(2000);
	//To select the radiobutton
	WebElement radio=driver.findElement(By.id("demo-priority-high"));
	radio.click();
	// To select the checkbox
	WebElement colour1=driver.findElement(By.id("cb_red"));
	colour1.click();
	WebElement colour2=driver.findElement(By.id("cb_blue"));
	colour2.click();
	Thread.sleep(3000);
	//Deselect the red colour:
	colour1.click();
	driver.close();
}
}