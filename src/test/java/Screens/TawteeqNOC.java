package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	public class TawteeqNOC extends BaseScreen {


		public TawteeqNOC(AppiumDriver driver) {
			super(driver);

		}
	
	public void user_will_click_on_tawteeq_noc() throws InterruptedException {
		Thread.sleep(5000);
		ScrollUtil.swipeUp(2, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Tawtheeq NOC']")).click();
}

	public void user_will_clicks_and_selects_the_community() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Community']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate & Arc']")).click();
	}

	public void user_will_clicks_and_selcts_the_precincts() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Community']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate & Arc']")).click();
	}

	public void user_will_click_and_selects_the_unit() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Unit']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate - T1 - 4212']")).click();
	}

	public void user_selects_owner_type() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Owner Type Individual']")).click();

	}

	public void user_upload_title_deed() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Title Deed-UPLOAD FILE']")).click();

		ScrollUtil.Upload_1st((AndroidDriver) driver);

	}

	public void user_uploads_eid_front_side_copy() throws InterruptedException {
		//driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Owner's EID Front side copy-UPLOAD FILE']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='UPLOAD FILE']")).click();
         ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_uploads_eid_back_side_copy() throws InterruptedException {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
		
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Owner`s EID Back side copy-UPLOAD FILE']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_upload_signed_tawteeq_noc() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Signed Tawtheeq NOC-UPLOAD FILE']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_uploads_add_bill() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-ADDC Bill-UPLOAD FILE']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_clik_tawteeq_submit() throws InterruptedException {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
		
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqNoc-Submit']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();
		Thread.sleep(9000);

	}


}
