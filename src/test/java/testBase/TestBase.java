package testBase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class TestBase {

    public static WebDriver driver;
    public Logger logger;
    public Properties p;

    public TestBase() {
    }

    @BeforeClass(groups = {"sanity", "regression", "master"})
    @Parameters({"browser", "os"})
    public void setUp(String br, String os) throws IOException {

        p = new Properties();
        FileReader file = new FileReader("./src//test//resources//config.properties");
        p.load(file);

        if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
            DesiredCapabilities cap = new DesiredCapabilities();

            if (os.equalsIgnoreCase("windows")) {
                cap.setPlatform(Platform.WIN11);
            } else if (os.equalsIgnoreCase("mac")) {
                cap.setPlatform(Platform.MAC);
            } else {
                System.out.println("Invalid platform");
                return;
            }

            switch (br.toLowerCase()) {
                case "chrome":
                    cap.setBrowserName("chrome");
                    break;
                case "edge":
                    cap.setBrowserName("microsoft Edge");
                    break;
                default:
                    System.out.println("invalid browser");
                    return;
            }
            String remoteUrl = "http://localhost:4444/wd/hub";
            driver = new RemoteWebDriver(new URL(remoteUrl), cap);
        }

        if (p.getProperty("execution_env").equalsIgnoreCase("local")) {


            switch (br.toLowerCase()) {
                case "chrome":
                    driver = new ChromeDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                default:
                    System.out.println("Invalid browsers");
                    return;
            }

        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("URL"));
        driver.manage().window().maximize();
        logger = LogManager.getLogger(this.getClass());
    }

    public String captureScreen(String name) {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;

        File src = ts.getScreenshotAs(OutputType.FILE);
        String path = ".\\screenshots\\" + name + "_" + timeStamp + ".png";
        File target = new File(path);
        src.renameTo(target);
        return path;
    }

    @AfterClass(groups = {"sanity", "regression", "master"})
    public void teamDown() {
        driver.quit();
    }
}
