package codePractice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertsCode {
	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new EdgeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}

	@AfterMethod
	public void close() {
		driver.close();
	}

	@Test
	public void alertType1() throws InterruptedException {
		driver.findElement(By.xpath("//div//button[@onclick=\"alertbox()\"]")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		System.out.println("Accepted");
	}

	@Test
	public void alertType2() {
		driver.findElement(By.cssSelector("a[href=\"#CancelTab\"]")).click();
		driver.findElement(By.xpath("//button[@onclick=\"confirmbox()\"]")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.switchTo().alert().dismiss();
		String msg = driver.findElement(By.cssSelector("p#demo")).getText();
		System.out.println("Message 1:" + msg);
	}

	@Test
	public void alertType3() throws InterruptedException {
		driver.findElement(By.xpath("//a[@href=\"#Textbox\"]")).click();
		driver.findElement(By.cssSelector("button[class='btn btn-info']")).click();
		driver.switchTo().alert().sendKeys("World!!");
		Thread.sleep(2000);
		Alert al = driver.switchTo().alert();
		al.accept();
		// al.dismiss();
		String msg1 = driver.findElement(By.cssSelector("p#demo1")).getText();
		System.out.println("Message 2:" + msg1);
	}
}
