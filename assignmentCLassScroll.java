package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class assignmentCLassScroll {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://www.myntra.com/");
	Thread.sleep(1000);
	JavascriptExecutor js=(JavascriptExecutor) driver;
	WebElement location = driver.findElement(By.xpath("//*[text()='HISTORY OF MYNTRA']"));
	Point loc = location.getLocation();
	int x = loc.getX();
	int y=loc.getY();
	System.out.println(loc.getX());
	System.out.println(loc.getY());
	js.executeScript("window.scrollBy"+loc);
	
}
}
