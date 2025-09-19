package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;


	
	public class Add_unit extends BaseScreen {


		public Add_unit(AppiumDriver driver) {
			super(driver);

		}
		
		public void user_will_click_on_add_unit() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Add Unit']")).click();
			Thread.sleep(2000);

		}

		public void user_click_on_i_am_a_tenant() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Add-unit-user-type radio btn']")).click();

		}

		public void user_click_on_next_au() throws InterruptedException {
			
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Add-unit-user-type next btn']")).click();
			Thread.sleep(2000);

		}
		
		public void user_click_on_select_community_unit_number_dd() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Add-unit-request-select-community popup']")).click();
			Thread.sleep(2000);

		}

		public void click_and_selects_community_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='RegCommunity-CommunityDropdown']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Bateen']")).click();
			Thread.sleep(2000);

		}

		public void click_and_selects_precinct_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='RegisterCommunity-Precinct/Building Dropdown']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Bateen Park Villas']")).click();
			Thread.sleep(2000);

		}

		public void click_and_selects_unit_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='RegisterCommunity-UnitDropdown']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-V - 001']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-V - 001']")).click();
			Thread.sleep(2000);

		}

		public void user_click_on_unit_details_done() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Community-Done btn']")).click();
			Thread.sleep(2000);

		}

		public void user_click_on_resident_details1_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Add-unit-request-resident-details popup']")).click();
			Thread.sleep(2000);

		}

		public void user_enters_contact_number_au() {
			driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Telephone input']")).sendKeys("586795456");

		}

		public void user_click_and_select_the_occupation_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Resident1-Occupation']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Information and communications technology operations and user support technician']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Information and communications technology operations and user support technician']")).click();
			Thread.sleep(2000);

		}

		public void user_click_and_select_the_nationality_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Resident1-Nationality']")).click();
			Thread.sleep(3000);
            driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Albanian']")).click();
			Thread.sleep(2000);
            driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Albanian']")).click();
			Thread.sleep(2000);

		}

		public void user_click_resident_done_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Resident1-Done-Button']")).click();
			Thread.sleep(2000);

		}

		public void user_click_on_occupancy_details_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Add-unit-request-occupancy-details popup']")).click();
			Thread.sleep(2000);

		}

		public void user_click_and_select_start_date() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-Start Date']")).click();
            driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[5]/android.view.ViewGroup/android.widget.TextView")).click();
			Thread.sleep(2000);

		}

		public void user_click_and_select_end_date_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-End Date']")).click();
            driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
			Thread.sleep(2000);

		}

		public void user_uploads_id_proof_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Add-unit-request-occupancy-details popup']")).click();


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

		public void user_uploads_agreement_copy_au() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-UPLOAD CONTRACT / AGREEMENT COPY']")).click();
			Thread.sleep(3000);

			driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
			Thread.sleep(4000);
	        driver.findElement(By.xpath("//android.view.View[@resource-id='com.android.camera:id/v9_shutter_button_internal']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.android.camera:id/inten_done_apply']")).click();

			Thread.sleep(7000);
		}

		public void user_click_on_occupancy_submit_au() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Occupancy-Submit Btn']")).click();

		}

		public void user_click_on_final_submit() throws InterruptedException {
			Thread.sleep(2000);

			driver.findElement(By.xpath("//android.widget.TextView[@text='Submit']")).click();
			driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();

 
		}

		


}
