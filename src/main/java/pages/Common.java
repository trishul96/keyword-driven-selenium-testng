package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Common {

    private WebDriver driver;
    private WebDriverWait wait;

    public Common(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ===================== LOGIN FLOW =====================

    public void OpenSite() {
        driver.get("https://www.saucedemo.com/");
    }

    public void EnterUsername(String username) {
        driver.findElement(By.id("user-name")).sendKeys(username);
    }

    public void EnterPassword(String password) {
        driver.findElement(By.id("password")).sendKeys(password);
    }

    public void ClickLogin() {
        driver.findElement(By.id("login-button")).click();
    }

    public void VerifyHomePage(String expectedText) {
        String actual = driver.findElement(By.className("title")).getText();
        if (!actual.contains(expectedText)) {
            throw new RuntimeException("Home page verification failed");
        }
    }

    // ===================== CART FLOW =====================

    public void AddToCart(String itemName) {
        String addBtnXpath =
                "//div[text()='" + itemName + "']" +
                "/ancestor::div[@class='inventory_item']//button";

        driver.findElement(By.xpath(addBtnXpath)).click();
    }

    public void VerifyCartCount(String expectedCount) {
        String count = driver.findElement(
                By.className("shopping_cart_badge")
        ).getText();

        if (!count.equals(expectedCount)) {
            throw new RuntimeException("Cart count mismatch");
        }
    }

    // ===================== CHECKOUT FLOW =====================

    // 1️⃣ Click cart icon
    public void ClickCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }

    // 2️⃣ Click checkout
    public void ClickCheckout() {
        driver.findElement(By.id("checkout")).click();
    }

    // 3️⃣ Enter checkout details
    // Excel format → FirstName|LastName|Zip
    public void EnterCheckoutDetails(String data) {
        String[] values = data.split("\\|");

        driver.findElement(By.id("first-name")).sendKeys(values[0]);
        driver.findElement(By.id("last-name")).sendKeys(values[1]);
        driver.findElement(By.id("postal-code")).sendKeys(values[2]);
    }

    // 4️⃣ Click continue
    public void ClickContinue() {
        driver.findElement(By.id("continue")).click();
    }

    // 5️⃣ Print price in console
    public void PrintItemPrice() {
        String price = driver.findElement(
                By.className("inventory_item_price")
        ).getText();

        System.out.println("✅ Item Price is: " + price);
    }
}
