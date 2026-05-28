package stepDefinitions;

import com.aventstack.extentreports.ExtentReports;
import core.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import reporting.ExtentManager;

public class Hooks extends BaseTest {

        private static ExtentReports extent = ExtentManager.getReports();

        @Before
        public void beforeScenario() {
            initDriver();
            // Extent test start can be triggered here if needed per scenario
        }

        @After
        public void afterScenario() {
            quitDriver();
            // flush done in ExtentManager shutdown if desired
        }
    }


