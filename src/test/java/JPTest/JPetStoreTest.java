package JPTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import PageObject.ValidateHomePage;

public class JPetStoreTest {
	WebDriver driver;
	ValidateHomePage jp;

	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	}

	@AfterTest
	public void close() {
		driver.close();
	}

	@Test
	public void loginPage() {
		jp = new ValidateHomePage(driver);
		jp.sign();
		jp.login();
		System.out.println(driver.getTitle());
	}
}
