package Screens;

import org.openqa.selenium.By;
import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;
public class MoveInRequest extends BaseScreen {


		public MoveInRequest(AppiumDriver driver) {
			super(driver);

		}
	
	
	public void user_will_click_on_move_inrequest() {
		
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Move-in Request']")).click();

	}

	public void click_and_selects_community_mir() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveIn-Unit']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Community-Unit-Al Naseem - B - 5 - 11']")).click();
		Thread.sleep(4000);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Community-Done btn']")).click();

	}

	public void click_and_selects_precinct_mir() {
	    
	}

	public void click_and_selects_unit_mir() {
	  
	}

	public void select_no_of_peoples_mir() throws InterruptedException {
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveIn-Select Number of People']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Adults Plus']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NOP-Done btn']")).click();
		Thread.sleep(2000);

	}

	public void click_resident_details1_mir() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveIn-Resident Details 1']")).click();

	}

	public void enter_contact_number_of_resident_mir() {
	   
	}

	public void click_and_select_the_resident_occupation_mir() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveIn-Resident Details 1']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Information and communications technology operations and user support technician']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Information and communications technology operations and user support technician']")).click();

	}

	public void click_and_select_nationality_mir() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Resident1-Nationality']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Afghan']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Afghan']")).click();

	}

	public void click_on_done_mir() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Resident1-Done-Button']")).click();

	}

	public void click_on_documents() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Documents ']")).click();
		
	}

	public void uploads_electricity_and_water_receipts_mir() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='UPLOAD PHOTO']")).click();
		ScrollUtil.Upload_1st((AndroidDriver) driver);

	}

	public void uploads_district_cooling_receipt() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='UPLOAD PHOTO']")).click();
		Thread.sleep(3000);
        driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
		Thread.sleep(4000);
        driver.findElement(By.xpath("//android.view.View[@resource-id='com.android.camera:id/v9_shutter_button_internal']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.android.camera:id/inten_done_apply']")).click();
        Thread.sleep(4000);
	}

	public void click_on_done_documents() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Done']")).click();

	}

	public void click_on_emergency_contact() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveIn-Emergency Contact']")).click();

	}

	public void enter_name_mir() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Emergency-Name']")).sendKeys("Test");

	}

	public void enter_email_mir() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Emergency-Name']")).sendKeys("Test123@gmail.com");

	}

	public void enter_contact_number_mir() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveIn-Emergency Contact']")).sendKeys("589876789");

	}

	public void click_and_select_emirates_of_residence_mir() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Emergency-Emirate of Residence']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Ajman']")).click();

	}

	public void click_on_done_for_emergency() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Emergency-Done Btn']")).click();

	}

	public void click_on_occupancy_details_mir() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Occupancy Details ']")).click();

	}

	public void click_and_select_inspection_date_mir() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Move-in Date & Time *']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.TextView")).click();
        driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[7]/android.view.ViewGroup")).click();
	    driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup")).click();
	
	
	    driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
		driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();
		Thread.sleep(4000);
        driver.findElement(By.xpath("//android.view.View[@resource-id='com.android.camera:id/v9_shutter_button_internal']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.android.camera:id/inten_done_apply']")).click();

		Thread.sleep(8000);
	}

	public void click_and_select_movein_date_and_time_mir() {
	  
	}

	public void click_on_submit_ocuupancy() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-Submit Btn']")).click();

	}

	public void user_clik_submit_mir() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveIn-Verify btn']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();


	}

	

}
