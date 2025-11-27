package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;
import testCases.TC001_AccountRegistrationTest;

public class BaseClass {
	
	public WebDriver driver;
	//public Logger logger;
	public Properties p;
	
	protected static final Logger logger = LogManager.getLogger(BaseClass.class);
	
	//logger= LogManager.getLogger(this.getClass()); //log4j2 object	
	
	
	@BeforeClass
	@Parameters({"os", "browser"})
	public void setup (String os, String br) throws IOException{
		
		//loading config.perperties file
		FileReader file=new FileReader(".//src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		switch(br.toLowerCase()) {
		case "chrome":WebDriverManager.chromedriver().setup();driver=new ChromeDriver();break;
		case "edge":WebDriverManager.edgedriver().setup(); driver = new EdgeDriver();break;
		case "firefox":WebDriverManager.firefoxdriver().setup();driver=new FirefoxDriver();break;
		default: System.out.println("Invalid browsers");
		return;}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.get(p.getProperty("appURL"));	//reading url from properties file
		driver.manage().window().maximize();
	}
	
	public String randomeString() {
		String generatingstring=RandomStringUtils.randomAlphabetic(5);
		return generatingstring;
	}
	
	public String randomeNumber() {
		String generatingStringNum=RandomStringUtils.randomNumeric(10);
		return generatingStringNum;
		
	}
	
	public String randomeAlphaNumeric() {
		String generatingstring=RandomStringUtils.randomAlphabetic(5);
		String generatingStringNum=RandomStringUtils.randomNumeric(10);
		return (generatingstring+"@"+generatingStringNum);
		
	}
	
	@AfterClass
	public void teardown() {
		//driver.quit();
		driver.close();
	}
	

}