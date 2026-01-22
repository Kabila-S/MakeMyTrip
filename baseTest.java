import org.example.driver.DriverFactory;
import org.example.driver.DriverManager;
import org.example.utils.ConfigReader;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class baseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ConfigReader.load();
        DriverManager.initDriver();
        DriverManager.getDriver().get(ConfigReader.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
