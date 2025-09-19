package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;


	
	
	public class OutOfHome extends BaseScreen {


		public OutOfHome(AppiumDriver driver) {
			super(driver);

		}
		public void user_click_on_out_home() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dashboard-Out of Home Mode']")).click();

		}

		public void user_click_on_new() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Trip-New btn']")).click();

		}

		public void user_click_go_date() {
			driver.findElement(By.xpath("//android.widget.Button[@resource-id='undefined.day_2023-06-30']")).click();

		  // driver.findElement(By.xpath("//android.widget.Button[@content-desc=' Friday 30 June 2023 ']")).click();
		}

		public void user_click_on_go_next_button() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripStartDate-Next btn']")).click();

		}

		public void user_click_and_select_hour() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripStart-Hour']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-02']")).click();

		}

		public void user_click_and_select_minutes() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripStart-Minutes']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-10']")).click();

		}

		public void user_click_go_time_next_button() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripStartTime-Next btn']")).click();

		}

		public void user_clcik_back_date() {
			driver.findElement(By.xpath("//android.widget.Button[@resource-id='undefined.day_2023-06-30']")).click();

		}

		public void user_click_on_back_next_button() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripEndDate-Next btn']")).click();

		}

		public void user_clcik_and_select_back_hours() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripEnd-Hour']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-02']")).click();

		}

		public void user_clcik_and_select_back_minutes() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripEnd-Minutes']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-10']")).click();

		}

		public void user_clcik_back_time_next_button() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TripEndTime-Next btn']")).click();

		}

		public void user_clcik_and_select_unit_number_dropdown() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ICM-Unit Number']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate - T1 - 4106']")).click();

		}

		public void user_enter_emergency_contact_name_ooh() {
			//driver.findElement(By.xpath("//android.widget.EditText[@resource-id='ICM-Emergency Contact Name']")).sendKeys("Basava");

		}

		public void user_enter_emergency_cotact_email_ooh() {
			//driver.findElement(By.xpath("//android.widget.EditText[@resource-id='ICM-Emergency Contact Email Id']")).sendKeys("Basava@123.com");

		}

		public void user_enter_emergency_contact_number_ooh() {
			//driver.findElement(By.xpath("//android.widget.EditText[@resource-id='ICM-Emergency Contact Mobile No']")).sendKeys("+917760757026");

		}

		public void user_enter_emergency_contact_emirates_id_ooh() {
			//driver.findElement(By.xpath("//android.widget.EditText[@resource-id='ICM-Emergency Contact Emirates ID']")).sendKeys("123456789365258");

		}

		public void user_enter_note_ooh() {
			driver.findElement(By.xpath("//android.widget.EditText[@resource-id='ICM-Notes']")).sendKeys("mobile test");

		}

		public void user_click_on_submit_button_ooh() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ICM-Submit btn']")).click();

		}

		

}
