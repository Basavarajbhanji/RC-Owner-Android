package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;

public class NOC_TrafficePoliceDamageToProperty extends BaseScreen {


	public NOC_TrafficePoliceDamageToProperty(AppiumDriver driver) {
		super(driver);

	}


	public void user_will_click_on_noc_traffic_police_for_property_damage() throws InterruptedException {
		//		String txt="NOC for Traffic Police Damage to Property";
		//		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
		Thread.sleep(3000);
		ScrollUtil.swipeUp(2, (AndroidDriver) driver);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- NOC for Traffic Police Damage to Property']")).click();

	}

	public void user_click_and_selects_unit_noctp() {

	}

	public void user_uploads_driving_license() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='DrivingLicense-UPLOAD PHOTO']")).click();
		ScrollUtil.Upload_1st((AndroidDriver) driver);

	}

	public void user_uploads_local_authority_report() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='LocalAuthority/Representative-UPLOAD PHOTO']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_uploads_vehicle_registration_copy() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='VehicleRegistrationCopy-UPLOAD PHOTO']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);
	}

	public void user_uploads_proof_of_payment() throws InterruptedException {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);


		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ProofofPayment-UPLOAD PHOTO']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_enters_comment() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='comment-Comment (Max. 2000 characters)']")).sendKeys("Testing");

	}

	public void user_click_submit_noctp() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='submitNOC-Submit']")).click();

	}





}
