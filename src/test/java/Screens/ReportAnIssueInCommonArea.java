package Screens;

import org.openqa.selenium.By;

import base.BaseScreen;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;


	
	public class ReportAnIssueInCommonArea extends BaseScreen {


		public ReportAnIssueInCommonArea(AppiumDriver driver) {
			super(driver);

		}
	
	
	
	public void user_click_on_report_an_issue_in_dashboard() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dashboard-Report an Issue']")).click();

	}

	public void user_click_on_report_an_issue_ric() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ReportAnIssue-tabs-Report an Issue']")).click();

	}

	public void user_click_on_report_a_issue_in_common_area_ric() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='ReportAnIssue-Report an Issue in Common Area']")).click();
		driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();

	}

	public void user_upload_image_ric() throws InterruptedException {
		driver.findElement(By.xpath("//android.widget.TextView[@text='UPLOAD']")).click();

		
		driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
		driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();
		Thread.sleep(2000);
		




		driver.findElement(By.xpath("//android.view.View[@resource-id='com.android.camera:id/v9_shutter_button_internal']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.android.camera:id/inten_done_apply']")).click();

		Thread.sleep(5000);

	}

	public void user_click_and_selects_precinct_ric() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueInCommonArea-Precinct']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Ansam 2']")).click();

	}

	public void user_click_and_select_floor_ric() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueInCommonArea-Floor']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Floor 3']")).click();

	}

	public void user_click_and_select_common_area_ric() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueInCommonArea-Common Area']")).click();
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='Dropdown-Garbage Room B']")).click();

	}

	public void user_enters_additional_ote_ric() {
		driver.findElement(By.xpath("//android.widget.EditText[@resource-id='IssueInCommonArea-Additional Notes']")).sendKeys("Test");
               // asset name
		driver.findElement(By.xpath("//android.widget.EditText['/hierarchy/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.LinearLayout/android.widget.FrameLayout/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[2]/android.view.ViewGroup[2]/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[7]/android.widget.EditText']")).sendKeys("Test");

	}

	public void user_click_on_done_ric() {
		driver.findElement(By.xpath("//android.view.ViewGroup[@resource-id='IssueInCommonArea-Done btn']")).click();

	}

	

}
