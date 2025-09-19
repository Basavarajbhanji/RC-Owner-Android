package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;




public class NOC_UnitAlteration extends BaseScreen {


	public NOC_UnitAlteration(AppiumDriver driver) {
		super(driver);

	}


	public void user_will_click_on_noc_for_unit_alteration() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- NOC for Unit Alteration']")).click();

	}

	public void click_and_selects_the_noc_ua_unit() {
		//
	}

	public void user_enters_type_of_alteration() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocUnitAlteration-Type of Alteration']")).sendKeys("test");

	}

	public void user_enters_name_of_contractor() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocUnitAlteration-Name of Contractor']")).sendKeys("test");

	}

	public void user_enters_conntacxt_person_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocUnitAlteration-Contact Person Name']")).sendKeys("test");

	}

	public void user_enters_email_nocua() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocUnitAlteration-Email']")).sendKeys("test@123.com");

	}

	public void user_enters_phone_number_nocua() {
		driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Telephone input']")).sendKeys("587678568");
	}

	public void user_enters_consultant_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocUnitAlteration-Consultant Name']")).sendKeys("test");

	}

	public void user_uploads_proposed_archie_layout() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUnitAlteration-Proposed Architectural-UPLOAD PHOTO']")).click();

		ScrollUtil.Upload_1st((AndroidDriver) driver);
	}

	public void user_uploads_liense_of_appointed_cntractor() throws InterruptedException {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUnitAlteration-Trade License-UPLOAD PHOTO']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_enters_additional_note_nocua() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocUnitAlteration-Additional Notes']")).sendKeys("test");

	}

	public void user_clik_submit_nocua() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUnitAlteration-Submit']")).click();

	}



}
