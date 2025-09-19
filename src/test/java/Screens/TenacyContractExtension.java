package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	public class TenacyContractExtension extends BaseScreen {


		public TenacyContractExtension(AppiumDriver driver) {
			super(driver);

		}
	
	
	public void user_will_click_on_teacy_contract_extension() {
		ScrollUtil.swipeUp(2, (AndroidDriver) driver);

		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ServiceRequest- Tenancy Contract Extension']")).click();

	}

	public void user_will_click_and_select_contract_start_date_tce() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='contractSD-Contract Start Date']")).click();
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();

	}

	public void user_will_clicks_and_selcts_contract_end_date_tce() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='contractED-Contract End Date']")).click();
        driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[5]/android.view.ViewGroup[6]/android.view.ViewGroup/android.widget.TextView")).click();
	}

	public void user_uploads_tawtheeq_contract_tce() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='tawtheeqContract-UPLOAD PHOTO']")).click();
        ScrollUtil.Upload_1st((AndroidDriver)driver);
	}

	public void user_uploads_tenacy_contract_tce() throws InterruptedException {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='TenancyContract-UPLOAD PHOTO']")).click();

        ScrollUtil.upload_2nd((AndroidDriver)driver);

	}

	public void user_clik_submit_tce() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='tenancyContract-Submit']")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@text='I AGREE']")).click();
	

	}

}
