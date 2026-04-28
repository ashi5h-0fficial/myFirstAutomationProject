package testCases;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	WebDriver driver;
	public Logger logger;

	@BeforeClass
	@Parameters({ "os", "browser" })
	public void setup(String os, String bro) throws IOException {

		// Loading properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		Properties ps = new Properties();
		ps.load(file);

		logger = LogManager.getLogger(this.getClass());

		switch (bro.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Invalid driver..");
			return;
		}
//		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.get("https://tutorialsninja.com/demo/");
		driver.get(ps.getProperty("appURL"));
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
