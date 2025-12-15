package tests;

import base.BaseTest;
import core.ExcelReader;
import core.KeywordExecutor;
import core.ExtentManager;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.util.List;

public class RunKeywordTest extends BaseTest {

    @Test
    public void runKeywords() {

        ExtentTest test = ExtentManager.createTest("Keyword Driven Test - SauceDemo");

        String excelPath = System.getProperty("user.dir")
                + "/src/test/resources/keywords.xlsx";

        System.out.println("Excel Loaded From: " + excelPath);

        List<ExcelReader.Step> steps =
                ExcelReader.readSteps(excelPath, "Sheet1");
 
        if (steps == null || steps.isEmpty()) {
            test.fail("Excel loaded but NO test steps found");
            Assert.fail("Excel is empty or sheet missing");
        }

        KeywordExecutor executor = new KeywordExecutor(driver);
        executor.executeSteps(steps);
    }

    // 🔥 ABSOLUTELY REQUIRED — fixes stale / old report issue
    @AfterClass(alwaysRun = true)
    public void tearDownReport() {
        ExtentManager.flush();
    }
}
