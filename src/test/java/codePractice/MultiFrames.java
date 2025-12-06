package codePractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultiFrames {
	WebDriver driver;

	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
	}

	@AfterTest
	public void close() {
		// driver.close();
	}

	@Test
	public void switchToMultiFrameTab() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)");

		WebElement mult = driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']"));
		Thread.sleep(3000);
		mult.click();

		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[src=\"MultipleFrames.html\"]")));
		WebElement innerIframe = driver.findElement(By.xpath("//iframe"));
		driver.switchTo().frame(innerIframe);

		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("Narendra");
	}

}
