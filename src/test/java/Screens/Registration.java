package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.When;
import utilities.ScrollUtil;


	
	
	public class Registration extends BaseScreen {


		public Registration(AppiumDriver driver) {
			super(driver);

		}
	
	
	
	public void user_click_on_register_button() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='login-REGISTER btn']")).click();
	}

	public void user_selects_user_type_and_click_next() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='userType-owner']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='userType-Next-btn']")).click();

	}

	public void user_will_enter_email_id_and_click_verify() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Reg-Email ID']")).sendKeys("abcd@1234.com");
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Reg-Verify btn']")).click();

	}

	public void user_click_on_close_popup() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='CLOSE']")).click();

	}

	public void user_click_on_community_details() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Reg-Unit']")).click();

	}

	public void click_and_select_the_r_community() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='RegCommunity-CommunityDropdown']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Zeina']")).click();

	}

	public void click_and_select_the_r_precinct() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='RegisterCommunity-Precinct/Building Dropdown']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Zeina Precinct E']")).click();

	}

	public void click_and_select_the_r_unit_and_click_on_done() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='RegisterCommunity-UnitDropdown']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-E1 - 004']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-E1 - 004']")).click();
		
		//click done
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Community-Done btn']")).click();

		//driver.findElement(By.xpath("//android.widget.TextView[@text='OK']")).click();


	    
	}

	public void user_enter_r_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Reg-Name']")).sendKeys("Name");

	}

	public void user_enter_r_phone_number() {
		driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Telephone input']")).sendKeys("589873249");

	}

	public void user_enter_po_box_number() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Reg-PO Box']")).sendKeys("12345");

	}

	public void user_enter_passport_o_remirates_id() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Reg-Passport No/Emirates Id']")).sendKeys("123456789");

	}

	public void user_enter_city_or_country() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Reg-City/Country']")).sendKeys("India");
		ScrollUtil.swipeUp(1, (AndroidDriver) driver);
	}

	public void user_clicks_and_select_nationality() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Reg-Nationality']")).click();
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='Dropdwon-Search']")).sendKeys("india");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Indian']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Indian']")).click();

    }

	public void user_click_and_selects_sales_and_purchase_agreement_date() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='Reg-Sales and Purchase Agreement Date null']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
		//driver.findElement(By.xpath("//android.widget.TextView[@text='30']")).click();
		Thread.sleep(3000);

	}

	public void user_uploads_r_title_deed() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Reg-Title Deeds-UPLOAD PHOTO']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
		ScrollUtil.Upload_1st((AndroidDriver) driver);

	}

	public void user_uploads_r_emirates_id() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Reg-Title Deeds-Emirates ID']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_click_on_r_submit() throws InterruptedException {
		
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Reg-Verify btn']")).click();
		Thread.sleep(7000);

	}
	
	
	
	

}
