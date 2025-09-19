import java.awthb.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class Chrome_options {

	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException, AWTException {

		System.setProperty("webdriver.chrome.driver", "./Software/chromedriver.exe");
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--remote-allow-origins=*");

		driver=new ChromeDriver(options);
		//driver=new EdgeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);

		//driver.get("https://exalogico-my.sharepoint.com/:x:/g/personal/sreoshi_c_exalogic_co/ERvpmu-TEOVDjaI-1GCaZowBXQIr7DliepD0P6EYbPnWbw?wdOrigin=TEAMS-ELECTRON.p2p.bim&wdExp=TEAMS-CONTROL&wdhostclicktime=1681963186951&web=1");


		driver.get("https://provis.realcube.estate");
		driver.findElement(By.name("username")).sendKeys("c5029c@mail188.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("EX@logi(123");
		driver.findElement(By.xpath("//*[@id=\"loginDiv\"]/form/button")).click();
		//driver.findElement(By.xpath("//*[@id=\"changePassword\"]/div/div[2]/div/div[2]/button")).click();

		Robot robot =new Robot ();
		for (int i = 0; i < 100; i++) {
			if(10%2==0) {
				robot.keyPress(KeyEvent.VK_F5);
				robot.keyRelease(KeyEvent.VK_F5);
				Thread.sleep(150000);

			}else{

				robot.keyPress(KeyEvent.VK_F5);
				robot.keyRelease(KeyEvent.VK_F5);
				Thread.sleep(90000);
			}
		}
    }
}
