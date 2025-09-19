package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;



public class MS_DeliveryDisposal extends BaseScreen {


	public MS_DeliveryDisposal(AppiumDriver driver) {
		super(driver);

	}

	public void user_will_click_on_services() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Services']")).click();


	}

	public void user_will_click_on_new_service_request() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='New Service Request']")).click();
Thread.sleep(2000);
	}

	public void user_will_click_delivery_disposal() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Delivery/Disposal Request']")).click();

	}

	public void user_will_click_and_select_unit_number() {
		driver.findElement(By.xpath("//android.widget.ViewGroup[@resource-id='D/DR-Unit NumberGate - T1 - 4106']")).click();

		driver.findElement(By.xpath("//android.widget.ViewGroup[@resource-id='Dropdown-Gate - T1 - 4905']")).click();


	}

	public void user_will_enter_contact_person_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='D/DR-Contact Person Name']")).sendKeys("basava");

	}

	public void user_will_enter_contact_person_number() {
		driver.findElement(By.xpath("//android.widget.EditText[@content-desc='Telephone input']")).sendKeys("971581234567");
		//driver.findElement(By.xpath("//android.widget.ViewGroup[@resource-id='D/DR-Contact Person Number']")).sendKeys("581234567");

	}

	public void user_will_select_type_of_request() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='Delivery']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='Delivery']")).click();

	}

	public void user_will_select_no_items() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='D/DR-Number of Items Plus']")).click();

	}

	public void user_will_click_and_select_delivery_date() {
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='D/DR-Delivery/Disposal Date null']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='D/DR-Time Slot']")).click();
		
		driver.findElement(By.xpath("//android.widget.TextView[@text='09:00 - 09:29']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='Done']")).click();

	}

	public void user_will_enter_item_description() {
		
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='D/DR-Items Description']")).sendKeys("basava");
		ScrollUtil.swipeUp(1, (AndroidDriver)driver);
	}

	public void user_will_click_on_submit() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='D/DR-Submit']")).click();

	}




}
