package codePractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SynchronizationExample {
	//used waits explicit,implicit,thread.sleep
	//used softassertions
	//performed dropdown actions
	//keyboard actions
	//scroll down
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}

	@AfterTest
	public void tearDown() throws Exception {
		Thread.sleep(3000);
		driver.close();
	}

	@Test
	public void login() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@type=\"password\"]")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();

	}
	@Test(dependsOnMethods = "login")
	public void admin() {
		WebElement adminPage=driver.findElement(By.xpath("//span[normalize-space()='Admin']"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(adminPage));
		adminPage.click();
		String uri=driver.getCurrentUrl();
		SoftAssert as=new SoftAssert();
		as.assertTrue(uri.contains("admin"));
	}
	
	@Test(dependsOnMethods = "admin")
	public void dropDownUsers() {
		WebElement userRole=driver.findElement(By.xpath("(//div[contains(text(),'-- Select --')])[1]"));
		userRole.sendKeys(Keys.ARROW_DOWN);
		userRole.sendKeys(Keys.ENTER);
		
		WebElement status=driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]"));
		status.sendKeys(Keys.ARROW_DOWN);
		status.sendKeys(Keys.ENTER);
		
		driver.findElement(By.cssSelector("button[type=\"submit\"]")).click();
		
		WebElement recordsFound = driver.findElement(By.xpath("//span[contains(., 'Records Found')]"));
		String rf=recordsFound.getText();
		String splitted=rf.substring(0, 4);
		System.out.println("No. of Records :"+splitted);
		
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,400)");
	}
}
