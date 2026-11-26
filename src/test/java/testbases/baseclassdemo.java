package testbases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.compress.archivers.dump.DumpArchiveEntry.TYPE;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import io.opentelemetry.sdk.autoconfigure.spi.ConfigProperties;

public class baseclassdemo {
public static WebDriver driver;

	public static Logger logger;

	public Properties p; 



	@BeforeClass(groups={ "Master", "Sanity", "Regression" })

	@Parameters({"browser", "os"})



	public void setup(String br, String os) throws IOException



	{

		//loading properties file



		 FileReader file=new FileReader("C:\\Users\\Kaviya\\eclipse-workspace\\NeworangeHRM\\src\\test\\resources\\config.properties");



		 p=new Properties();



		 p.load(file);



			logger=LogManager.getLogger(this.getClass());  //lOG4J2


			if(p.getProperty("execution_env").equalsIgnoreCase("remote"))



			{



				DesiredCapabilities capabilities=new DesiredCapabilities();



				//os



				if(os.equalsIgnoreCase("windows"))



				{



					capabilities.setPlatform(Platform.WIN10);



				}


				else if (os.equalsIgnoreCase("linux"))
{






					capabilities.setPlatform(Platform.LINUX);



				}



				else



				{



					System.out.println("No matching os");



					return;



				}



				//browser


			    switch(br.toLowerCase())
			    {
			        case "chrome":
			            capabilities.setBrowserName("chrome");	
			            break;
			        case "edge":
			            capabilities.setBrowserName("Edge");
			      
			        case "firefox":
			            capabilities.setBrowserName("firefox");
			            break;

			        default:
			            System.out.println("No matching browser");
			            return;
			    }


			    driver = new RemoteWebDriver(new URL("http://localhost:4444"),capabilities);



			}





			if(p.getProperty("execution_env").equalsIgnoreCase("local "))



			{

	 

				  switch (br.trim().toLowerCase()) {



				



				case "chrome" : driver=new ChromeDriver(); break;



				case "edge" : driver=new EdgeDriver(); break;



				case "firefox": driver=new FirefoxDriver(); break;



				default : System.out.println("Invalid browser name.."); 
				return;
				}
			}   
			
			
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10) );

      

         driver.manage().window().maximize();

      

        driver.get(p.getProperty("URL"));
    


     }
	

	
		public String captureScreen(String name) {
			String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
			TakesScreenshot screenshot = (TakesScreenshot)driver;//takescreenshot
		File sourcefile =  screenshot.getScreenshotAs(OutputType.FILE);//save
		String path  = System.getProperty("user.dir")+"\\screenshots\\"+name+"-"+ timeStamp +".png";
		File targetfile  = new File(path);
		sourcefile.renameTo(targetfile);//rename
		return path;//use to send to lister class  
		
		}
		
		@AfterClass
		public void tear()
		{
			driver.close();
		}
}
