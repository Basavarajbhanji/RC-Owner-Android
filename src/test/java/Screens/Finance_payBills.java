package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;


	
	public class Finance_payBills extends BaseScreen {


		public Finance_payBills(AppiumDriver driver) {
			super(driver);

		}
	
	
	public void user_click_on_my_finances() {
		
		//driver.findElement(By.xpath("//android.widget.TextView[@text='Update Later']")).click();

		driver.findElement(By.xpath("//android.widget.TextView[@text='My Finance']")).click();

	}

	public void user_click_on_pay_bills_fbp() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='finance-Pay Bills']")).click();

	}

	public void user_click_on_pay_now_fpb() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='GOT IT']")).click();

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='PayBill-PAY NOW btn']")).click();

	}

}
