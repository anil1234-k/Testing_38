package ParallelTesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.*;

public class Parallel_02 {

	public static WebDriver driver;
	public Select sc;
	@BeforeTest
	@Parameters({"browser", "URL"})
	public void LoginApplication(String br, String url) {
		if (br.equals("Chrome")) {
			driver = new ChromeDriver();
			} else if (br.equals("Edge")){
           driver = new EdgeDriver();
		}
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
	
	@Test(priority=1)
	public  void LoginApplication() {
		driver.findElement(By.xpath("(//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("(//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.className("//button[@type='submit']")).click();
	}
	
	@Test(priority=2)
	public  void LogoutApplication() {
	WebElement ar =	driver.findElement(By.className("oxd-userdropdown-name"));
	ar.click();
	
	Select sc1 = new Select(ar);
	sc1.selectByVisibleText("Logout");
		
	}
		
	@AfterTest
	public  void Close() {
		driver.close();
		
	}
	}

