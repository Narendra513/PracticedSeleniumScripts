package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ValidateHomePage {
	private WebDriver driver;
	By signIn=By.xpath("//a[contains(text(),'Sign In')]");
	
	By username=By.name("username");
	
	By password=By.name("password");
	
	By loginButt=By.name("signon");
	
	public ValidateHomePage(WebDriver driver){
		this.driver=driver;
	}
	
	public void sign() {
		driver.findElement(signIn).click();
	}
	
	public void login() {
		driver.findElement(username).sendKeys("j2ee");
		
		driver.findElement(password).clear();
		driver.findElement(password).sendKeys("j2ee");
		
		driver.findElement(loginButt).click();	}
}
