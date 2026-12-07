package launchbrowser.org;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://qavbox.github.io/demo/webtable/");
	WebElement table=driver.findElement(By.id("table02"));
	System.out.println("Table head content");
	System.out.println("_______________________________");
	List<WebElement> head=table.findElements(By.tagName("thead"));
	for(int i=0;i<head.size();i++) {
		WebElement index=head.get(i);
		String Title =index.getText();
		System.out.println(Title);
		System.out.println("To print the single row");
		
	}
	List<WebElement> e = table.findElements(By.xpath("//table[@id='table02']//tbody//tr[2]"));
	for(WebElement a:e) {
		System.out.println(a.getText());
	}
	WebElement one= table.findElement(By.xpath("//table[@id='table02']//tbody//tr[4]//td[3]"));
	System.out.println("one");
	driver.close();
}
}
