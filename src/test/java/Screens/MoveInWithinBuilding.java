package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import utilities.ScrollUtil;


	
	public class MoveInWithinBuilding extends BaseScreen {


		public MoveInWithinBuilding(AppiumDriver driver) {
			super(driver);

		}
	
	
	
	
	public void user_will_click_on_move_in_within_building() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Move-in Within Building']")).click();

	}

	public void user_click_on_select_number_of_peoples() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Select Number of People ']")).click();

	}

	public void user_add_number_of_peoples() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Adults Plus']")).click();

	}

	public void user_click_on_people_done_btn_mwc() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NOP-Done btn']")).click();
          Thread.sleep(3000);
	}

	public void user_click_on_emergency_contact_mwc() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Emergency Contact ']")).click();

	}

	public void user_enters_the_name_mwc() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Emergency-Name']")).sendKeys("basava");

	}

	public void user_enters_email_mwc() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Emergency-Email']")).sendKeys("basava123@gmail.com");

	}

	public void user_enters_phone_number_mwc() {
		driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Telephone input']")).sendKeys("589867589");

	}

	public void user_click_and_select_emirates_mwc() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Emergency-Emirate of Residence']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Ajman']")).click();

	}

	public void user_click_on_emergency_done_btn_mwc() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Emergency-Done Btn']")).click();

	}

	public void user_click_on_occupncy_details_mwc() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Occupancy Details ']")).click();

	}

	public void user_click_no_mwc() {
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='MoveIn-No Btn']")).click();

	}

	public void user_click_and_select_occupancy_start_date_mwc() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-Start Date']")).click();
        driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
	}

	public void user_click_and_select_occupancy_end_date_mwc() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-End Date']")).click();
        driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
	}

	public void user_uploads_id_proof_mwc() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-UPLOAD UAE ID / PASSPORT']")).click();
        ScrollUtil.Upload_1st((AndroidDriver)driver);
        ScrollUtil.swipeUp(1, (AndroidDriver)driver);
	}

	public void user_uploads_contract_agreement_copy_mwc() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-UPLOAD CONTRACT / AGREEMENT COPY']")).click();
        ScrollUtil.upload_2nd((AndroidDriver)driver);

	}

	public void user_click_on_occupancy_submit_btn_mwc() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-Submit Btn']")).click();

	}

	public void user_click_on_move_in_date_and_time_mwc() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Move-in Date & Time ']")).click();
        driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
	       Thread.sleep(3000);
			driver.findElement(By.xpath("//android.widget.TextView[@text='30 June, 2023  ']")).click();

	}

	public void user_click_on_final_submit_btn_mwc() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Submit']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();
	       Thread.sleep(3000);


	}



}
