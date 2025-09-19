package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	public class TawtheekContract extends BaseScreen {


		public TawtheekContract(AppiumDriver driver) {
			super(driver);

		}
	
	
		public void user_will_click_on_tawteeq_contract() throws InterruptedException {
			

			Thread.sleep(5000);
			
			ScrollUtil.swipeUp(2, (AndroidDriver) driver);
			
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Tawtheeq Contract']")).click();

		   
		}

		public void user_will_selects_the_community() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Community']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate & Arc']")).click();
		}

		public void user_will_selcts_the_precincts() throws InterruptedException {
			
			Thread.sleep(3000);
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Precinct']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-The Gate']")).click();
		}

		public void user_will_selects_the_unit() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Unit Number']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate - T1 - 4106']")).click();
		}

		

		public void user_uploads_tenant_eid_front_side_copy() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Tenant’s EID Front side copy-UPLOAD FILE']")).click();
            ScrollUtil.Upload_1st((AndroidDriver) driver);

		}

		public void user_uploads_tenant_eid_back_side_copy() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Tenant’s EID Back side copy-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_uploads_owner_eid_front_side_copy() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Owner’s EID Front side copy-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_uploads_owner_eid_back_side_copy() throws InterruptedException {
			String txt="Note:Please ensure your signature matches your Emirates ID signature";
			ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Owner’s EID Back side copy-UPLOAD FILE']")).click();

            ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_uploads_addc_bill() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-ADDC Bill-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_upload_distract_cooling_bill() throws InterruptedException {
			ScrollUtil.swipeUp(1, (AndroidDriver) driver);
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-District Cooling Bill-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_will_upload_the_title_deed() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Title Deed-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_upload_signed_tenacy_contract() throws InterruptedException {
			String txt="SUBMIT";
			ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
			
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Signed Tenancy Contract-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

 
		}

		public void user_upload_tawtheeq_waiver_liability_form() throws InterruptedException {

			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Tawtheeq signed by the owner-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_upload_proof_of_payment() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Proof of Payment-UPLOAD FILE']")).click();
			ScrollUtil.upload_2nd((AndroidDriver) driver);

		}

		public void user_select_the_request_tenant_to_pay() throws InterruptedException {
			//ScrollUtil.swipeUp(1, (AndroidDriver) driver);
			String txt="SUBMIT";
			ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);
			
			driver.findElement(By.xpath("//android.widget.TextView[@text='Request the tenant to pay']")).click();
			
		}

		public void user_click_on_tawteeq_contract_submit() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TawtheeqContract-Submit btn']")).click();
			
			driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();
			Thread.sleep(5000);
		}



}
