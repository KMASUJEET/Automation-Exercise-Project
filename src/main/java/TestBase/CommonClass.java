package TestBase;
import java.io.File;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class CommonClass {
public Properties P;
public Logger logger;
public static WebDriver driver; 
	@BeforeClass
	@Parameters({"browser","os"})
	public void  LaunchBrowser(String browser,String os )  throws Exception {
		FileReader file = new FileReader(".//src//main//java//Config.Properties");
		P=new Properties();  
		P.load(file);
		logger= LogManager.getLogger(this.getClass()); 
		switch(browser.toLowerCase()) {
		case "chrome" :driver=new ChromeDriver();break;
		case "firefox":driver=new FirefoxDriver();break;
		case "edge"   :driver=new EdgeDriver();break;
		default:System.out.println("Enter Valid BrowserName:");break;
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to(P.getProperty("Url"));
	}
	@AfterClass
	public void  TeardownBrowser() {
		driver.quit();
	} 
	public String CaptureScreen (String tname) {
		String timeStamp= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		
		TakesScreenshot takesScreenshot=( TakesScreenshot)driver;
		File sourcefile= takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\ScreenShots\\"+tname+" "+timeStamp+".png";
		File targetFile= new File(targetFilePath);	
		 
		sourcefile.renameTo(targetFile);
				return targetFilePath;
					 
	 }
}
