package Assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

public class Soft_Assertion {
		public static WebDriver driver;
		public Select sc;
		@Parameters({"browser", "URL"})
		@BeforeClass
		public void openApp(String br, String url) {
			if(br.equals("Chrome")) {
				driver = new ChromeDriver();
			}
			else if(br.equals("Edge")) {
				driver = new EdgeDriver();
			}
			
			driver.get(url);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		@Test
		public void LoginApp() {
			driver.findElement(By.id("username")).sendKeys("anwesh26");
			driver.findElement(By.id("password")).sendKeys("anwesh26#");
			driver.findElement(By.id("login")).click();
		}
		
		@Test(dependsOnMethods="LoginApp")
		public void VerificationSearchhotel() throws InterruptedException {
			String Expected_Title = "Adactin.com - Search Hotel12";
			String Actual_Title = driver.getTitle();
			
			SoftAssert sa = new SoftAssert();
			
			sa.assertEquals(Actual_Title, Expected_Title, "Title verification failed");

	        WebElement location = driver.findElement(By.id("location"));
	        sc = new Select(location);
	        sc.selectByIndex(3);

	        WebElement noofrooms = driver.findElement(By.id("room_nos"));
	        sc = new Select(noofrooms);
	        sc.selectByIndex(2);

	        WebElement checkIn = driver.findElement(By.id("datepick_in"));
	        checkIn.clear();
	        checkIn.sendKeys("28/06/2025");

	        WebElement checkOut = driver.findElement(By.id("datepick_out"));
	        checkOut.clear();
	        checkOut.sendKeys("30/06/2025");
	        
	        driver.findElement(By.id("Submit")).click();
	        
	        sa.assertAll();
}
}
