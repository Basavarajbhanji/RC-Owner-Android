package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
	
	public class AccessPass_request extends BaseScreen {


		public AccessPass_request(AppiumDriver driver) {
			super(driver);

		}
	
	public void user_will_click_on_access_pass_rquest() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Access Pass Request']")).click();
	}

	public void user_will_click_and_select_the_unit_number() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='APR-Unit NumberGate - T1 - 4106']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Gate - T1 - 4905']")).click();


	}

	public void user_selects_access_type() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='APR-Access Type']")).click();

	}

	public void user_will_select_reason_for_request() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='APR-Reason for Request-Damage']")).click();

	}

	public void user_will_enter_number_of_cards() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='APR-Number of cards each']")).sendKeys("1");
	}

	public void user_will_enter_remarks() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='APR-Remarks / more Information']")).sendKeys("Test");

	}

	public void user_will_click_access_pass_submit() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='APR-Submit btn']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();

	}



}
