package Com_Reusable_class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;


public class BaseClass {

	public static WebDriver driver;
	@BeforeSuite
	@Parameters({"browser", "URL"})
	public void OpenApplication(String br, String url) {
		if(br.equals("Chrome")) {
			driver = new ChromeDriver();
		}else if(br.equals("Edge")) {
			driver = new EdgeDriver();
		}
		
		
	driver.get(url);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@AfterSuite
	public void CloseApplication() {
		driver.close();
	}
	
}
