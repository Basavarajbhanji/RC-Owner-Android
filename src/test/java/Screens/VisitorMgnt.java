package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	
	public class VisitorMgnt extends BaseScreen {


		public VisitorMgnt(AppiumDriver driver) {
			super(driver);

		}
	
	
	public void user_will_click_on_visitor_mgnt() throws InterruptedException {
		
		Thread.sleep(3000);
		ScrollUtil.swipeUp(4, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Visitor Registration']")).click();
	}

	public void user_will_enter_mobile_number() {
		   driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Telephone input']")).sendKeys("589878654");

	}

	public void user_will_enter_visitor_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='visitorName-Visitor Name']")).sendKeys("Test");

	}

	public void user_will_enter_visitor_email() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='visitorEmail-Visitor Email']")).sendKeys("abcd@123.com");

	}

	public void user_will_click_and_select_visitor_type() {
//		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='visitorType-Visitor TypeGuest']")).click();
//		
//		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='visitorType-Visitor TypeGuest']")).click();

	}

	public void user_will_upload_visitor_id() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='viewattachment-UPLOAD FILE']")).click();

		driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
		driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();
		Thread.sleep(4000);




		driver.findElement(By.xpath("//android.view.View[@resource-id='com.android.camera:id/v9_shutter_button_internal']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.android.camera:id/inten_done_apply']")).click();

		Thread.sleep(7000);
	}

	public void user_will_click_and_select_community() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='community-Community']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate & Arc']")).click();

	}

	public void user_will_click_and_select_precincts() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='community-Community']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate & Arc']")).click();


	}

	public void user_will_click_and_select_unitnumber() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='UnitNumber-Unit Number']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate - T1 - 4106']")).click();

	}

	public void user_will_click_and_select_check_indate() {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='checkInDate-Check In Date']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();

	}

	public void user_will_click_and_select_check_in_time() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='checkInTime-Check In Time']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-02:00']")).click();

	}

	public void user_will_click_and_select_check_outdate() {
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='checkOutDate-Check Out Date null']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();

	}

	public void user_will_select_frequest_user() {
		   //driver.findElement(By.xpath("")).click();

	}

	public void user_will_add_additional_note() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='additionalNotes-Additional Notes']")).sendKeys("testing");
	}

	public void user_will_click_on_visitor_submit() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='submitregistration-Submit']")).click();

	}



}
