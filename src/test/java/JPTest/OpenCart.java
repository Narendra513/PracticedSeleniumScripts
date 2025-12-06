package JPTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OpenCart {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.opencart.com/index.php?route=account/register");
	}
	@AfterTest
	public void close() {
		//driver.close();
	}
	
	@Test
	public void register() throws InterruptedException {
		Thread.sleep(3000);
		//driver.findElement(By.xpath("(//a[contains(text(),'Register')])[1]")).click();
		
		driver.findElement(By.name("username")).sendKeys("Narendra");
		driver.findElement(By.id("input-firstname")).sendKeys("Nani");
		driver.findElement(By.name("lastname")).sendKeys("ABC");
		driver.findElement(By.id("input-email")).sendKeys("qwerty@gmail.com");
		
		WebElement countryDrop=driver.findElement(By.id("country_id"));
		Select se=new Select(countryDrop);
		se.selectByValue("India");
		
		driver.findElement(By.name("password")).sendKeys("Qwerty@1234");
		
		WebElement registerButton=driver.findElement(By.xpath("//button[@class=\"btn btn-primary btn-lg hidden-xs\"]"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeSelected(registerButton));
		
		registerButton.click();
	}
}
