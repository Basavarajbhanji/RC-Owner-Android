package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;



public class NOC_Utilitiues extends BaseScreen {


	public NOC_Utilitiues(AppiumDriver driver) {
		super(driver);

	}

	public void user_will_click_on_noc_for_utilities() throws InterruptedException {
		Thread.sleep(5000);
		ScrollUtil.swipeUp(2, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- NOC for Utilities']")).click();
	}

	public void clicks_and_selects_the_community() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Community']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Bandar']")).click();

	}

	public void clicks_and_selcts_the_precincts() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Precinct']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Naseem']")).click();
	}

	public void click_and_selects_the_unit() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Unit']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Naseem - A - 1 - 04']")).click();
	}

	public void user_uploads_title_deed() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Title Deed-UPLOAD FILE']")).click();
		ScrollUtil.Upload_1st((AndroidDriver) driver);
	}

	public void user_uploads_addc_clearance() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-ADDC Clearance-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_upload_owner_eid_front_side_copy() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Owner EID/Passport Front side copy-UPLOAD FILE']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_upload_owner_eid_back_side_copy() throws InterruptedException {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Owner EID/Passport Back side copy-UPLOAD FILE']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_clik_utilities_submit() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Submit']")).click();

	}


}
