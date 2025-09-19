package utilities;

import static io.appium.java_client.touch.TapOptions.tapOptions;
import static io.appium.java_client.touch.WaitOptions.waitOptions;
import static io.appium.java_client.touch.offset.ElementOption.element;
import static io.appium.java_client.touch.offset.PointOption.point;
import static java.time.Duration.ofMillis;
import static org.openqa.selenium.interactions.PointerInput.Kind.TOUCH;
import static org.openqa.selenium.interactions.PointerInput.MouseButton.LEFT;
import static org.openqa.selenium.interactions.PointerInput.Origin.viewport;

import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;

public class ScrollUtil {
	
	
	 private final static PointerInput FINGER = new PointerInput(TOUCH, "finger");

	    public static void doSwipe(AppiumDriver driver, Point start, Point end, int duration) {
	        Sequence swipe = new Sequence(FINGER, 1)
	                .addAction(FINGER.createPointerMove(ofMillis(0), viewport(), start.getX(), start.getY()))
	                .addAction(FINGER.createPointerDown(LEFT.asArg()))
	                .addAction(FINGER.createPointerMove(ofMillis(duration), viewport(), end.getX(), end.getY()))
	                .addAction(FINGER.createPointerUp(LEFT.asArg()));
	        driver.perform(Arrays.asList(swipe));
	    }

	    public static void doTap(AppiumDriver driver, Point point, int duration) {
	        Sequence tap = new Sequence(FINGER, 1)
	                .addAction(FINGER.createPointerMove(ofMillis(0), viewport(), point.getX(), point.getY()))
	                .addAction(FINGER.createPointerDown(LEFT.asArg()))
	                .addAction(new Pause(FINGER, ofMillis(duration)))
	                .addAction(FINGER.createPointerUp(LEFT.asArg()));
	        
	        driver.perform(Arrays.asList(tap));
	    }

	
	
	public static WebElement scrollToTextByAndroidUIAutomator(String text, AndroidDriver driver) {

		return driver.findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().textContains(\""
						+ text + "\").instance(0))"));

	}

	public static void swipeUp(int numberOfTimes, AndroidDriver driver) {
		Dimension dimension = driver.manage().window().getSize();
		Point start = new Point((int) (dimension.width * 0.5), (int) (dimension.height * 0.9));
		Point end = new Point((int) (dimension.width * 0.2), (int) (dimension.height * 0.1));
		for (int i = 0; i < numberOfTimes; i++) {
		doSwipe(driver, start, end, 1000); // with duration 1s
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	
	
	public static void tap(AndroidDriver driver) {
		
		Dimension dimension = driver.manage().window().getSize();
		Point forTap = new Point((int)(dimension.width*0.5), (int)(dimension.height*0.9));
		doTap(driver, forTap, 200); //with duration 200ms
	}
	

	

	public static void swipeDown(int numberOfTimes, AndroidDriver driver) {
		Dimension dimension = driver.manage().window().getSize();

		Point start = new Point((int) (dimension.width * 0.2), (int) (dimension.height * 0.2));
		Point end = new Point((int) (dimension.width * 0.5), (int) (dimension.height * 0.8));
		for (int i = 0; i < numberOfTimes; i++) {
		doSwipe(driver, start, end, 1000); // with duration 1s
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	
	
	public static void swipeLeft(int numberOfTimes, AndroidDriver driver) {
		Dimension dimension = driver.manage().window().getSize();
		Point start = new Point((int) (dimension.width * 0.9), (int) (dimension.height * 0.5));
		Point end = new Point((int) (dimension.width * 0.1), (int) (dimension.height * 0.5));
		for (int i = 0; i < numberOfTimes; i++) {
		doSwipe(driver, start, end, 1000); // with duration 1s
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}

	
	public static void swipeRight(int numberOfTimes, AndroidDriver driver) {
		Dimension dimension = driver.manage().window().getSize();
		Point start = new Point((int) (dimension.width * 0.1), (int) (dimension.height * 0.5));
		Point end = new Point((int) (dimension.width * 0.8), (int) (dimension.height * 0.5));
		for (int i = 0; i < numberOfTimes; i++) {
		doSwipe(driver, start, end, 1000); // with duration 1s
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	
	
	
	//Tap to an element for 250 milliseconds
    public void tapByElement (AndroidDriver driver, WebElement androidElement) {
        new TouchAction(driver)
            .tap(tapOptions().withElement(element(androidElement)))
            .waitAction(waitOptions(ofMillis(250))).perform();
    }
    //Tap by coordinates
    public void tapByCoordinates (AndroidDriver driver,int x,  int y) {
        new TouchAction(driver)
            .tap(point(x,y))
            .waitAction(waitOptions(ofMillis(250))).perform();
        
    }
    
    
    
public static void reset(AndroidDriver driver) throws InterruptedException {
		//driver.launchApp();
		driver.resetApp();
		Thread.sleep(3000);
		driver.quit();
	}

public static void launch(AndroidDriver driver) throws InterruptedException {
	driver.resetApp();
	
}

public static void Upload_1st(AndroidDriver driver) throws InterruptedException {
	driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
	driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//android.widget.Button[@resource-id='com.android.packageinstaller:id/permission_allow_button']")).click();
	Thread.sleep(4000);
    driver.findElement(By.xpath("//android.view.View[@resource-id='com.android.camera:id/v9_shutter_button_internal']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.android.camera:id/inten_done_apply']")).click();
    Thread.sleep(8000);
}

public static void upload_2nd(AndroidDriver driver) throws InterruptedException {
	
	driver.findElement(By.xpath("//android.widget.TextView[@text='Take a Photo']")).click();
	Thread.sleep(4000);
    driver.findElement(By.xpath("//android.view.View[@resource-id='com.android.camera:id/v9_shutter_button_internal']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.android.camera:id/inten_done_apply']")).click();
    Thread.sleep(7000);
}


}




	

