package page_object_model;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Normal_page_object {
	WebDriver driver;
	public Normal_page_object(WebDriver driver) {
		this.driver=driver;

		}

By user=By.xpath("//input[@placeholder='Username']");
By psw=By.xpath("//input[@placeholder='Password']");
By button=By.xpath("//button[normalize-space()='Login']");

public void user_name_text(String usern) {
	driver.findElement(user).sendKeys(usern);
}
public void password(String password) {
	driver.findElement(psw).sendKeys(password);
}
	public void loginto() {
		driver.findElement(button).click();
		
	}
}

		

	
	

