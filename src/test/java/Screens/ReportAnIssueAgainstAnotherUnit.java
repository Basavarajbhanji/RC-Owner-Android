package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import utilities.ScrollUtil;


	
	public class ReportAnIssueAgainstAnotherUnit extends BaseScreen {


		public ReportAnIssueAgainstAnotherUnit(AppiumDriver driver) {
			super(driver);

		}
	
	
	public void user_click_report_an_issue_against_another_unit_ria() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ReportAnIssue-Report an Issue Against Another Unit']")).click();

	}

	public void user_uploads_image_ria() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='UPLOAD PHOTO']")).click();
		
		ScrollUtil.Upload_1st((AndroidDriver) driver);
		
		

	}

	public void user_click_and_select_category_ria() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueAgainstAnotherUnit-Category']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Residents Behaviour']")).click();

	}

	public void user_click_and_select_community_ria() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueAgainstAnotherUnit-Community']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Bandar']")).click();

	}

	public void user_click_and_select_precinct_ria() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueAgainstAnotherUnit-Precinct']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Al Naseem']")).click();
		ScrollUtil.swipeUp(1, (AndroidDriver)driver);
	}

	public void user_click_and_select_unit_number_ria() {
		
		
		//driver.findElement(By.xpath("//android.widget.EditText[@resource-id='IssueAgainstAnotherUnit-Unit Number']")).click();
		//driver.findElement(By.xpath("//android.widget.EditText[@resource-id='IssueAgainstAnotherUnit-Unit Number']")).sendKeys("100");
		//driver.findElement(By.xpath("//android.widget.TextView[@text='Unit Number *']")).sendKeys("100");
		driver.findElement(By.xpath("/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[5]/android.widget.EditText")).sendKeys("100");

	}

	public void user_enters_additional_note_ria() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='IssueAgainstAnotherUnit-Additional Notes']")).sendKeys("test");

	}

	public void user_click_on_done_ria() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueAgainstAnotherUnit-Done btn']")).click();

	}

	
	

}
