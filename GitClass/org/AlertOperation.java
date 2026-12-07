package launchbrowser.org;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertOperation {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.train2tech.com/alert");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[text()='Show Alert']")).click();
		//Alert handling
		//simple alert
		Alert si = 	driver.switchTo().alert();
		Thread.sleep(2000);
		si.accept();
		
		
		//Confirm alert
		driver.findElement(By.xpath("//button[text()='Show Confirm']")).click();
		Alert confirm = driver.switchTo().alert();
		Thread.sleep(2000);
		confirm.accept();
		
		//Sweet Modal Dialog
		driver.findElement(By.xpath("//button[text()='Open Modal']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Explore Courses']")).click();
		
		//prompt Alert
		driver.findElement(By.xpath("//button[text()='Show Prompt']")).click();
		Thread.sleep(2000);
		Alert prompt= driver.switchTo().alert();
		prompt.sendKeys("Atchu");
		Thread.sleep(2000);
		prompt.accept();
		Thread.sleep(2000);
		//Minimize and maximize
		driver.findElement(By.xpath("//button[text()='Open Min & Max']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@title='Maximize']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Close Dialog']")).click();
		Thread.sleep(2000);
		driver.close();
		
	}
	}

