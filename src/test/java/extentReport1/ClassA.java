package extentReport1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ClassA {

	public static WebDriver driver;
	public Select sc;
	@BeforeSuite
	public void OpenApplication() {
		driver = new ChromeDriver();
		driver.get("https://adactinhotelapp.com/index.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	@Test
	public void Login() {
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("anwesh26");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("anwesh26#");
		driver.findElement(By.xpath("//input[@type='Submit']")).click();
	}
	@Test (dependsOnMethods = {"Login"})
	public void SearchHotel() throws InterruptedException {
		WebElement location = driver.findElement(By.xpath("//select[@id='location']"));
		Select sc = new Select(location);
		sc.selectByIndex(2);
		
	   WebElement	NumberofRooms = driver.findElement(By.xpath("//select[@name='room_type']"));
	    sc = new Select(NumberofRooms); 
	   sc.selectByIndex(3);
	   
	   driver.findElement(By.xpath("//*[@id='datepick_in']")).sendKeys("28/06/2025");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id='datepick_out']")).sendKeys("30/06/2025");
		
		driver.findElement(By.xpath("//*[@id='Submit']")).click();
	}
	@Test (dependsOnMethods = {"SearchHotel"})
	public void SelectHotel() {
		driver.findElement(By.name("radiobutton_1")).click();
		driver.findElement(By.name("continue")).click();
	}
	@AfterSuite
	public void CloseApplication() {
		driver.close();
	}
	

}
