package base;

import org.openqa.selenium.OutputType;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import utilities.CommonUtils;
import utilities.ScrollUtil;

public class BaseSteps {
	
	
	public static AppiumDriver driver;
	public static String loadPropertyFile = "provisOwnerAndroid.properties";
	
	
	
	
	public byte[] getScreenshot() {
		
		return driver.getScreenshotAs(OutputType.BYTES);
		
	}
	
	
	
	public void setUp() {
		
		if(loadPropertyFile.startsWith("provisOwnerAndroid.properties")) {
			
			CommonUtils.loadAndriodConfProp(loadPropertyFile);
			CommonUtils.setAndroidCapabilities();
			driver = CommonUtils.getAndroidDriver();
			
			
		}else if(loadPropertyFile.startsWith("IOS_")) {
			
			
			
		}
		
		
	}
	
	
	public void reset() throws InterruptedException {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		
		ScrollUtil.reset((AndroidDriver) driver);
		//driver.resetApp();
	}
	
	public void launch() throws InterruptedException {
		
		ScrollUtil.launch((AndroidDriver) driver);
	}
	
	
	
	}
	
	


