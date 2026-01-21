package Com_TestCases;

import Com_Page_Objects.LoginPage;
import Com_Page_Objects.SearchHotel;
import Com_Reusable_class.BaseClass;

public class TC_02_SearchHotelFunctionality extends BaseClass {

	public LoginPage lp;
	public SearchHotel sh;
	public void SearchTest() {
		lp = new LoginPage(driver);
		lp.setusername();
		lp.setpassword();
		lp.clickloginButton();
		
		sh = new SearchHotel(driver);
		sh.setlocation();
		sh.setNumOfRooms();
		sh.SetCheckInDate();
		sh.SetCheckOutDate();
		sh.drpAdultPerRoom();
		sh.clickSubmit();
		
	}
}
