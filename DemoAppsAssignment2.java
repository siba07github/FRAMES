package frames;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAppsAssignment2 {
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
		driver.findElement(By.xpath("//*[text()='Nested with Multiple iframe']")).click();
		Thread.sleep(1000);
		driver.switchTo().frame(0);
		WebElement email = driver.findElement(By.xpath("//*[text()='Admin@gmail.com']"));
		String mailID = email.getText();
		System.out.println(mailID);
		WebElement password = driver.findElement(By.xpath("//*[text()='Admin@1234']"));
		String pass = password.getText();
		System.out.println(pass);
		WebElement confirmPassword = driver.findElement(By.xpath("//*[text()='Admin@1234']"));
		String confirmPass = confirmPassword.getText();
		System.out.println(confirmPass);
		//driver.switchTo().defaultContent(); // Back to main page
		driver.switchTo().frame(0);
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//input[@id=\"email\"]")).sendKeys(mailID);
		Thread.sleep(1000);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(pass);
		Thread.sleep(1000);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(2);
		driver.findElement(By.xpath("//input[@id=\"confirm\"]")).sendKeys(confirmPass);
		Thread.sleep(1000);
		driver.switchTo().parentFrame();
		driver.switchTo().frame(3);
		driver.findElement(By.xpath("//*[@id='submitButton']")).click();
		
		driver.switchTo().defaultContent();
		driver.quit();
	}
}
