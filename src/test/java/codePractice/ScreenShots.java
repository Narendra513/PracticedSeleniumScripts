package codePractice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class ScreenShots {
	static WebDriver driver;

	@Test
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://petstore.octoperf.com/actions/Catalog.action");
	}

	@Test
	public void singIn() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//a[text()='Sign In']")).click();
		driver.findElement(By.name("username")).sendKeys("j2ee");
		driver.findElement(By.cssSelector("input[value=\"Login\"]")).click();
		String welcomText = driver.findElement(By.cssSelector("div#WelcomeContent")).getText();
		System.out.println(welcomText);
		String expected = "Welcome XYZ!";
		if (!expected.equalsIgnoreCase(welcomText)) {
			try {
				screenshot();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		driver.findElement(By.xpath("//a[text()='Sign Out']")).click();
	}

	@AfterTest
	public void close() {
		driver.close();
	}

	public static void screenshot() throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File dest = new File("C:\\Eclipse-WorkSpace\\XYZ\\target\\resources\\petstorefail.jpg");
		File src = ts.getScreenshotAs((OutputType.FILE));
		Files.copy(src, dest);

	}
}
