package Com_Page_Objects;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.openqa.selenium.support.ui.Select;

public class SearchHotel {

		/*    3 parts
		   1) Constructor
		   2) Identifying the WebElements 
	       3) Creating the Actions  */
		public static WebDriver driver;
		public Select sc;
	public SearchHotel(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		// 2) Identifying the WebElements
		@FindBy(id="location")
		WebElement drpLocation;
		
		@FindBy(id="room_nos")
		WebElement drpnumOfRooms;
		
		@FindBy(id="datepick_in")
		WebElement txtCheckInDate;
		
		@FindBy(id="datepick_out")
		WebElement txtCheckOutDate;
		
		@FindBy(id="adult_room")
		WebElement drpAdultPerRoom;
		
		@FindBy(xpath="//*[@id='Submit']")
		WebElement searchbtn;
		
	//	3) Creating the Actions
		
		public void setlocation() {
			 sc = new Select(drpLocation);
			sc.selectByIndex(2);
		}
		
		public void setNumOfRooms() {
			 sc = new Select(drpnumOfRooms);
			 sc.selectByIndex(3);
		}
		
		public void SetCheckInDate() {
			txtCheckInDate.sendKeys("30/06/2025");
		}
		
		public void SetCheckOutDate() {
			txtCheckOutDate.sendKeys("05/07/2025");
		}
		
		public void drpAdultPerRoom() {
			sc = new Select(drpAdultPerRoom);
			sc.selectByIndex(2);
		}
		
		public void clickSubmit() {
			searchbtn.click();
		}
	}

