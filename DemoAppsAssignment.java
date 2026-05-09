package frames;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAppsAssignment {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demoapps.qspiders.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Frames']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='iframes']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Multiple iframe']")).click();
		Thread.sleep(1000);
		driver.switchTo().frame(0);
		WebElement mailID = driver.findElement(By.xpath("//*[@id=\"email\"]"));
		mailID.sendKeys("siba@gmail.com");
		String mail = mailID.getAttribute("value");
		Thread.sleep(1000);
		WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("siba123");
		String pass = password.getAttribute("value");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"confirm-password\"]")).sendKeys("siba123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"submitButton\"]")).click();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys(mail);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(pass);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"submitButton\"]")).click();

		
		

	}

}
