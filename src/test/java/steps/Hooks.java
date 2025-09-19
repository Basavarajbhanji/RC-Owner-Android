package steps;

import base.BaseSteps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BaseSteps{
	
	
	@Before
	public void beforeHook() throws InterruptedException {
		setUp();
		launch();
	}
	
	
	@After
	public void afterHook(Scenario scenario) throws InterruptedException {
		
		if(scenario.isFailed()) {
			
			scenario.attach(getScreenshot(), "image/png", scenario.getName());
			
		}
		reset();
	}
}
