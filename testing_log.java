package page_object_model;

import java.sql.Driver;
import java.time.Duration;

import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class testing_log {
	WebDriver driver;
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	
}

	@Test
	void testlogg() {
	Normal_page_object lo=new Normal_page_object(driver);
	lo.password("hussain");
	lo.password("hussain1234");
	lo.loginto();
	}
	@AfterClass
void down()
{
driver.quit();
		


  
	}
	
	{
		
	}
	
	

}
