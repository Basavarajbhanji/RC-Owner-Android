package Screens;

import org.openqa.selenium.By;
import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import utilities.ScrollUtil;

public class MyPetRegistration extends BaseScreen {

	public MyPetRegistration(AppiumDriver driver) {
		super(driver);

	}

	public void user_will_click_my_pet_registration() throws InterruptedException {
		Thread.sleep(5000);

		ScrollUtil.swipeUp(1, (AndroidDriver) driver);
		driver.findElement(By.xpath("//android.widget.TextView[@text='My Pet Registration']")).click();

	}

	public void user_will_click_and_select_unit_number_mpr() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Move-out Request']")).click();

	}

	public void user_will_select_pet_type() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='PetReg-Pet Type Dog']")).click();

	}

	public void user_will_select_pet_gender() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='PetReg-Pet Gender Male']")).click();

	}

	public void user_will_enter_breed_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='PetReg-Breed']")).sendKeys("Desi");

	}

	public void user_will_enter_microchip_number() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='PetReg-Microchip Number']")).sendKeys("007");

	}

	public void user_will_enter_pet_name() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='PetReg-Pet Name']")).sendKeys("sheroo");

	}

	public void user_will_enter_pet_age() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='PetReg-Pet Age']")).sendKeys("15");

	}

	public void user_will_enter_pet_colour() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='PetReg-Pet Colour']")).sendKeys("black");

	}

	public void user_will_enter_pet_weight() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='PetReg-Pet Weight']")).sendKeys("15");

	}

	public void user_will_upload_pet_photo() throws InterruptedException {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='PetReg-Pet Photo-UPLOAD PHOTO']")).click();
		ScrollUtil.Upload_1st((AndroidDriver) driver);

	}

	public void user_will_upload_medical_report() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='PetReg-Copy of Historic Medical records-UPLOAD PHOTO']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_will_upload_pet_id() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='PetReg-Copy of Valid Pet ID-UPLOAD PHOTO']")).click();
		ScrollUtil.upload_2nd((AndroidDriver) driver);

	}

	public void user_will_click_on_submit_mpr() throws InterruptedException {
		String txt="SUBMIT";
		ScrollUtil.scrollToTextByAndroidUIAutomator(txt, (AndroidDriver) driver);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='PetReg-Submit btn']")).click();
		Thread.sleep(1000);

		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();

	}

}
