package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Common {

    private WebDriver driver;
    private WebDriverWait wait;

    public Common(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // -------------------- BASIC ACTIONS --------------------

    public void OpenSite() {
        driver.get("https://www.saucedemo.com/");
    }

    public void EnterUsername(String user) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                .sendKeys(user);
    }

    public void EnterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")))
                .sendKeys(pwd);
    }

    public void ClickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();
    }

    public void VerifyHomePage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
    }

    // -------------------- CART HELPERS --------------------

    private int getCartCount() {
        try {
            return Integer.parseInt(
                    driver.findElement(By.className("shopping_cart_badge")).getText().trim()
            );
        } catch (NoSuchElementException e) {
            return 0;
        }
    }

    // -------------------- ADD TO CART (CRITICAL FIX) --------------------

    public void AddToCart(String rawItemName) {

        String item = rawItemName.trim().toLowerCase().replace(" ", "-");

        int before = getCartCount();

        String addBtnId = "add-to-cart-" + item;
        String removeBtnId = "remove-" + item;

        WebElement addBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id(addBtnId))
        );

        addBtn.click();

        // 🔴 DEBUG VISIBILITY (REMOVE LATER IF YOU WANT)
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        // ✅ HARD UI CONFIRMATION
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id(removeBtnId)));

        // ✅ HARD ASSERT – cart must increase
        wait.until(d -> getCartCount() == before + 1);
    }

    // -------------------- VERIFY CART COUNT --------------------

    public void VerifyCartCount(String expected) {

        int actual = getCartCount();

        if (actual != Integer.parseInt(expected)) {
            throw new RuntimeException(
                    "Cart count mismatch | Expected=" + expected + " Actual=" + actual
            );
        }
    }
}
