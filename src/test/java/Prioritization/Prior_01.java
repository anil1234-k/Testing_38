package Prioritization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Prior_01 {

   public static WebDriver driver;
   
	@BeforeSuite
	public void OpenApplication() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/index.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(priority=2)
	public void loginFunctionality() {
		driver.findElement(By.id("username")).sendKeys("anwesh26");
		driver.findElement(By.id("password")).sendKeys("anwesh26#");
		driver.findElement(By.id("login")).click();
	}
	
	 @Test(priority = 3, dependsOnMethods = "loginFunctionality")
	    public void searchHotel() {
	        driver.findElement(By.id("datepick_in")).sendKeys("28/06/2025");
	    }

	    @Test(enabled = false)
	    public void Registration() {
	        driver.findElement(By.linkText("New User Register Here")).click();
	        driver.findElement(By.id("username")).sendKeys("Anil");
	        driver.findElement(By.id("password")).sendKeys("anil01");
	        driver.navigate().back();
	    }

	    @AfterSuite
	    public void closeApplication() {
	        driver.quit();		}
	}

