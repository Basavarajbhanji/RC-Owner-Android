package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;
public class MoveOutRequest extends BaseScreen {


		public MoveOutRequest(AppiumDriver driver) {
			super(driver);

		}
	
	public void user_will_click_on_move_outrequest() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Move-out Request']")).click();

	}

	public void click_and_selects_the_unit_mor() {
	
	}
	
//	public void user_uploads_addc_bills() {
//	    
//	}
//
//	public void user_uploads_district_cooling_document() {
//	   
//	}
//
//	public void user_click_and_select_furniture_move_out_date() {
//	 
//	}
	
	public void user_enter_reason_for_leaving() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='MoveOut-Reason for Leaving']")).sendKeys("Moving out ");

	 	}

	public void user_enter_location_for_leaving_mor() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='MoveOut-Location you’re moving to']")).sendKeys("Sharjah");

	}

	public void user_click_and_select_furniture_move_out_date_mor() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveOut-Furniture Move Out Date']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
         Thread.sleep(2000);
	}

	public void user_click_and_select_preffered_time_mor() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveOut-Preferred time']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-11:00']")).click();


	}

	public void user_click_and_selects_move_out_time_mor() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveOut-Preferred time']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-10:30']")).click();

	}

   public void user_click_and_select_move_out_date_mor() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveOut-Move-Out Date']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
		Thread.sleep(2000);
	}

	public void user_clik_submit_mor() throws InterruptedException {
        Thread.sleep(2000);

		ScrollUtil.swipeUp(2, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='MoveOut-Submit']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();


	}



}
