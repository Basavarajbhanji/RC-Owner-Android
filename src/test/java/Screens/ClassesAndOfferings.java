package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	
	public class ClassesAndOfferings extends BaseScreen {


		public ClassesAndOfferings(AppiumDriver driver) {
			super(driver);

		}
	
	
	
	
	public void user_click_on_my_community() {
		
		//selecting the community from dashboard 
		
		//driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Community']")).click();
		//driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dashboard-Classes and Offerings']")).click();

	}

	public void user_select_a_community() {
	//	driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dashboard-Classes and Offerings']")).click();

	}

	public void user_click_on_classes_and_offerings() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dashboard-Classes and Offerings']")).click();

	}

	public void click_on_book_now() throws InterruptedException {
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.TextView[@text='GOT IT']")).click();

		
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ClassListing-VF PRIVATE SWIMMING LESSONS-Book Now']")).click();

	}

	public void user_selects_week() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='SINGLE SESSION, 20 MINS']")).click();
 ScrollUtil.swipeUp(1, (AndroidDriver)driver);
	}

	public void user_selects_schedules() {
	   //--------------
	}

	public void user_click_and_selects_unit_ca() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ClassDetail-Select Unit']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Ansam 1 - 104']")).click();
		 //ScrollUtil.swipeUp(1, (AndroidDriver)driver);
		 String text = "PAY & BOOK";
		 ScrollUtil.scrollToTextByAndroidUIAutomator(text, (AndroidDriver)driver);

	}

	public void user_enters_number_of_applicants() throws InterruptedException {
		Thread.sleep(2000);

		//driver.findElement(By.xpath("//android.view.EditText[@resource-id='ClassDetail-Number of Applicants']")).click();
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='ClassDetail-Number of Applicants']")).sendKeys("1");

		
		//driver.findElement(By.xpath("//android.widget.TextView[@text='Number of Applicants *']")).sendKeys("1");

		Thread.sleep(2000);
		
		//Filling details
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ClassDetail-Applicant Detail 1']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='AplicantDetail-Applicant Name']")).sendKeys("Basava");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='AplicantDetail-Applicant Age']")).sendKeys("12");
		Thread.sleep(2000);

		
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='AplicantDetail-Gender']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Male']")).click();

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='AplicantDetail-Submit btn']")).click();

	}

	public void user_click_on_pay_and_book() {
		driver.findElement(By.xpath("//android.widget.TextView[@text='PAY & BOOK']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();

	}

	

}
