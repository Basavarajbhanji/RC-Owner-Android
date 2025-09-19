package Screens;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.offset.PointOption;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	
	public class NOC_UnitSale extends BaseScreen {


		public NOC_UnitSale(AppiumDriver driver) {
			super(driver);

		}
	
	
	
	
	public void user_will_click_on_noc_for_unit_sale() throws InterruptedException {
        Thread.sleep(5000);
		
		ScrollUtil.swipeUp(2, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- NOC for Unit Sale']")).click();

	}

	public void click_and_selects_the_community_noc_us() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Community']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Muneera']")).click();

	}

	public void click_and_selects_the_precinct_noc_us() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Precinct']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Maha 1']")).click();

	}

	public void click_and_selects_the_unit_noc_us() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocUtility-Unit']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-1406']")).click();

	}

	public void user_enters_buyer_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocForSale-Buyer Name']")).sendKeys("Tester");

	}

	public void user_enters_buyer_email_adress_NOCUS() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='NocForSale-Buyer Email Address']")).sendKeys("Tester123@gmail.com");

	}

	public void user_enters_contact_number_nocus() {
	   driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Telephone input']")).sendKeys("587897658");
	}

	public void user_uploads_addc_certificate() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-ADDC certificate-UPLOAD FILE']")).click();

ScrollUtil.Upload_1st((AndroidDriver) driver);
		
	}

	public void user_uploads_utilities_transfer_undertaking() throws InterruptedException {
		Thread.sleep(3000);
		//ScrollUtil.swipeUp(1, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-buyer(ADDC)-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

		
	}

	public void user_uploads_title_deed_noc_us() throws InterruptedException {
		ScrollUtil.swipeUp(1, (AndroidDriver) driver);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Title Deed-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_uploads_buyer_front_side_passport() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Buyer Front side Passport/EID copy-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_uploads_buyer_back_side_passport() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Buyer Back side Passport/EID copy-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);
        ScrollUtil.swipeUp(1, (AndroidDriver) driver);

	}

	public void user_uploads_seller_front_side_passport() throws InterruptedException {
		Thread.sleep(3000);


		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Seller Front side Passport/EID copy-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

        ScrollUtil.swipeUp(1, (AndroidDriver) driver);
	}

	public void user_uploads_seller_back_side_passport() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Seller Back side Passport/EID copy-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

        //ScrollUtil.swipeUp(2, (AndroidDriver) driver);
	}

	public void user_uploads_mou() throws InterruptedException {
		Thread.sleep(3000);

		

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-MOU-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

        ScrollUtil.swipeUp(1, (AndroidDriver) driver);
	}

	public void user_uploads_assignment_of_service_charge_seller() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-service charge seller-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_uploads_buyer_information_sheet() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Buyer information sheet-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

		ScrollUtil.swipeUp(1, (AndroidDriver) driver);

	}

	public void user_uploads_district_cooling_clearance() throws InterruptedException {

		Thread.sleep(3000);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-District cooling clearance-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);


	}

	public void user_uploads_gas_clearances() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Gas clearance-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);

		ScrollUtil.swipeUp(1, (AndroidDriver) driver);

	}

	public void user_uploads_undertaking_to_pay_service_charges() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Pay Service Charges-UPLOAD FILE']")).click();
		Thread.sleep(3000);
		ScrollUtil.upload_2nd((AndroidDriver) driver);
;
	}

	public void user_clicks_submit_nocus() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='NocForSale-Submit']")).click();

	}

	

}
