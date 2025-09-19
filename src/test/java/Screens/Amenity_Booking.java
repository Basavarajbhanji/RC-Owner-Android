package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	public class Amenity_Booking extends BaseScreen {


		public Amenity_Booking(AppiumDriver driver) {
			super(driver);

		}
		public void user_click_on_amenity_booking() throws InterruptedException {
			driver.findElement(By.xpath("//android.widget.TextView[@text='GOT IT']")).click();
			Thread.sleep(3000);


			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='CommunityDetail-Amenity Booking']")).click();

		}

		public void user_click_on_book_now_ab() {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='AmenityBooking-Meeting Area-Book Now btn']")).click();

		}

		public void user_enters_number_of_attendees_ab() throws InterruptedException {
			Thread.sleep(3000);
			ScrollUtil.swipeUp(1, (AndroidDriver)driver);
			driver.findElement(By.xpath("//android.widget.EditText[@resource-id='AmenityDetail-Number of Attendees']")).sendKeys("1");
			ScrollUtil.swipeUp(1, (AndroidDriver)driver);

		}

		public void user_click_and_select_the_date_ab() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='AmenityDetail-Check In Date']")).click();
            driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[3]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
            Thread.sleep(2000);

		}

		public void user_click_and_select_time_ab() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='AmenityDetail-Time Slot']")).click();
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-09:56 AM - 10:26 AM  ']")).click();
            Thread.sleep(2000);
			ScrollUtil.swipeUp(1, (AndroidDriver)driver);

		}

		public void user_click_on_pay_and_book_ab() throws InterruptedException {
			driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='AmenityDetail-Pay & Book btn']")).click();
            Thread.sleep(2000);

			driver.findElement(By.xpath("//android.widget.TextView[@text='OK']")).click();
            Thread.sleep(2000);

			driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();

		}
	
	

	}
