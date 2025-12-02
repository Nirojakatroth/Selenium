package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static WebDriver driver;
    public Properties p;

    protected static final Logger logger = LogManager.getLogger(BaseClass.class);
    
   
    @BeforeClass(groups= {"Sanity", "Regression", "Master"})
    @Parameters({ "os", "browser" })
    public void setup(String os, String br, ITestContext context) throws IOException {

        FileReader file = new FileReader(".//src//test//resources//config.properties");
        p = new Properties();
        p.load(file);
        
		/*
		 * if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
		 * 
		 * DesiredCapabilities capabilities = new DesiredCapabilities();
		 * 
		 * // OS if (os.equalsIgnoreCase("windows")) {
		 * capabilities.setPlatform(Platform.WINDOWS); } else if
		 * (os.equalsIgnoreCase("mac")) { capabilities.setPlatform(Platform.MAC); } else
		 * { System.out.println("No matching OS"); return; }
		 * 
		 * // Browser switch (br.toLowerCase()) { case "chrome":
		 * capabilities.setBrowserName("chrome"); break; case "edge":
		 * capabilities.setBrowserName("edge"); break; default:
		 * System.out.println("No matching browser"); return; }
		 * 
		 * driver = new RemoteWebDriver(new URL("http://192.168.80.95:4444/wd/hub"),
		 * capabilities); } else if
		 * (p.getProperty("execution_env").equalsIgnoreCase("local")) {
		 */

            switch (br.toLowerCase()) {


        case "chrome":
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-extensions");

            driver = new ChromeDriver(options);
            break;

        case "edge":
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            break;

        case "firefox":
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
            break;

        default:
            System.out.println("Invalid browser");
            return;
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get(p.getProperty("appURL"));
        
        context.setAttribute("driver", driver);
    }
 

    @AfterClass(groups= {"Sanity", "Regression", "Master"})
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // utility functions...

    public String randomeString() {
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomeNumber() {
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomeAlphaNumeric() {
        return RandomStringUtils.randomAlphabetic(5) + "@" + RandomStringUtils.randomNumeric(10);
    }
    
    
    public String captureScreen(String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\"
                + tname + "_" + timeStamp + ".png";

        File targetFile = new File(targetFilePath);

        FileHandler.copy(sourceFile, targetFile);

        return targetFilePath;
    }
}


