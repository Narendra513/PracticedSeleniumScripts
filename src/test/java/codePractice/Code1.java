package codePractice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class Code1 {
	public void abc() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		WebElement search = driver.findElement(By.className("gLFyf"));
		search.sendKeys("OrangeHRM", Keys.ENTER);

		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String title = driver.getTitle();
		System.out.println(title);
		Assert.assertEquals("OrangeHRM", title);
		driver.quit();
	}

	public static void main(String[] args) {
		Code1 cd = new Code1();
		cd.abc();
	}
}
