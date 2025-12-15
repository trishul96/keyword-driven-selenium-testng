package core;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.WebDriver;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.List;

public class KeywordExecutor {

    private final WebDriver driver;

    public KeywordExecutor(WebDriver driver) {
        this.driver = driver;
    }

    public void executeSteps(List<ExcelReader.Step> steps) {

        ExtentTest test = ExtentManager.getTest();

        for (ExcelReader.Step step : steps) {

            String keyword = step.keyword;
            String argument = step.argument;

            try {
                int dot = keyword.lastIndexOf(".");
                String className = keyword.substring(0, dot);
                String methodName = keyword.substring(dot + 1);

                Class<?> cls = Class.forName("pages." + className);

                Object obj;
                try {
                    Constructor<?> ctor = cls.getConstructor(WebDriver.class);
                    obj = ctor.newInstance(driver);
                } catch (NoSuchMethodException e) {
                    obj = cls.getDeclaredConstructor().newInstance();
                }

                Method method;

                if (argument != null && !argument.isEmpty()) {
                    method = cls.getMethod(methodName, String.class);
                    method.invoke(obj, argument);
                } else {
                    method = cls.getMethod(methodName);
                    method.invoke(obj);
                }

                // ✅ TAKE SCREENSHOT AFTER STEP EXECUTION
                String screenshotPath =
                        ScreenshotUtil.takeScreenshot(driver, methodName);

                // ✅ ATTACH CLICKABLE SCREENSHOT LINK
                test.pass(
                        "✔ " + keyword,
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(screenshotPath)
                                .build()
                );

                System.out.println("✔ Step Passed: " + keyword);

            } catch (Throwable t) {

                String screenshotPath =
                        ScreenshotUtil.takeScreenshot(driver, keyword);

                test.fail(
                        "✖ Step Failed: " + keyword,
                        MediaEntityBuilder
                                .createScreenCaptureFromPath(screenshotPath)
                                .build()
                );

                t.printStackTrace();
                throw new RuntimeException("Step failed: " + keyword);
            }
        }
    }
}
