package codePractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FrameCode {
	WebDriver driver;
	@BeforeTest
	public void setUp() {
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
	}

	@AfterTest
	public void close() {
		driver.close();
	}
	
	@Test
	public void switchToFrameTab() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.findElement(By.xpath("(//a[@href=\"SwitchTo.html\"])[1]")).click();
		//driver.findElement(By.xpath("//a[@href=\"SwitchTo.html\"]//parent::li[@class=\"dropdown active open\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"header\"]/nav/div/div[2]/ul/li[4]/ul/li[3]/a")).click();
		WebElement we=driver.findElement(By.cssSelector("iframe#singleframe"));
		driver.switchTo().frame(we);
		driver.findElement(By.xpath("/html/body/section/div/div/div/input")).sendKeys("Narendra");
	}
	
}
