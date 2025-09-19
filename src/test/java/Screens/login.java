package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	public class login extends BaseScreen {


		public login(AppiumDriver driver) {
			super(driver);

		}
		
		public void user_will_enters_email_as_and_password_as(String email, String password) {
	driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id=\"enviorment-Change dropdown\"]")).click();
	driver.findElement(By.xpath("(//android.view.ViewGroup[@resource-id=\"enviorment-urls\"])[3]")).click();
	//android.widget.TextView[@text="https://provis.realcube.estate/"]
	
	//android.view.ViewGroup[ttt@resource-id="enviorment-Change dropdown"]
	
//(//android.view.ViewGroup[@resource-id="enviorment-urls"])[3]

			
	//android.widget.TextView[@text="Enviorment Change Tap here to select the url"]
			
			driver.findElement(By.xpath("//android.widget.EditText[@resource-id='login-Email']")).sendKeys(email);
			driver.findElement(By.xpath("//android.widget.EditText[@resource-id='login-Password']")).sendKeys(password);

		}

		public void user_will_click_on_login() {
			driver.findElement(By.xpath("//android.widget.TextView[@text=\"Log in\"]")).click();
		}
		
		public void click_on_the_got_it() {
			driver.findElement(By.xpath("//android.widget.TextView[@text='GOT IT']")).click();

		}

		public void again_click_on_the_got_it() throws InterruptedException {
			driver.findElement(By.xpath("//android.widget.TextView[@text='GOT IT']")).click();
			Thread.sleep(1000);
			//driver.findElement(By.xpath("//android.widget.TextView[@text='GOT IT']")).click();

		}

		public void user_will_click_on_more() {
			driver.findElement(By.xpath("//android.widget.TextView[@text='More']")).click();

		}

		public void user_will_click_on_got_it_again() {
			driver.findElement(By.xpath("//android.widget.TextView[@text='GOT IT']")).click();

		}

		public void user_will_click_on_logout() throws InterruptedException {
			Thread.sleep(1000);
			ScrollUtil.swipeDown(1, (AndroidDriver) driver);
			driver.findElement(By.xpath("//android.widget.TextView[@text='Log Out']")).click();
			driver.findElement(By.xpath("//android.widget.Button[@text='LOGOUT']")).click();

		}


}
