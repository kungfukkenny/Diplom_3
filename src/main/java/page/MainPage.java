package page;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By personalCabinetButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.className("AppHeader_header__logo__2D0X2");

    private final By bunTab = By.xpath("//span[text()='Булки']");
    private final By sauceTab = By.xpath("//span[text()='Соусы']");
    private final By fillingTab = By.xpath("//span[text()='Начинки']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Нажать 'Войти в аккаунт'")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Нажать 'Личный кабинет'")
    public void clickPersonalCabinet() {
        wait.until(ExpectedConditions.elementToBeClickable(personalCabinetButton)).click();
    }

    @Step("Нажать 'Конструктор'")
    public void clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    @Step("Нажать на логотип")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    @Step("Нажать на вкладку 'Булки'")
    public void clickBunTab() {
        clickTabWithJsFallback(bunTab);
    }

    @Step("Нажать на вкладку 'Соусы'")
    public void clickSauceTab() {
        clickTabWithJsFallback(sauceTab);
    }

    @Step("Нажать на вкладку 'Начинки'")
    public void clickFillingTab() {
        clickTabWithJsFallback(fillingTab);
    }

    private void clickTabWithJsFallback(By locator) {
        try {
            WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(locator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", tab);
            Thread.sleep(200);
            tab.click();
        } catch (ElementClickInterceptedException e) {
            WebElement tab = driver.findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", tab);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    @Step("Проверить, что вкладка 'Булки' активна")
    public boolean isBunTabActive() {
        return wait.until(driver -> {
            WebElement tabSpan = driver.findElement(bunTab);
            WebElement parent = tabSpan.findElement(By.xpath("./.."));
            String classAttr = parent.getAttribute("class");
            return classAttr != null && classAttr.contains("current");
        });
    }

    @Step("Проверить, что вкладка 'Соусы' активна")
    public boolean isSauceTabActive() {
        return wait.until(driver -> {
            WebElement tabSpan = driver.findElement(sauceTab);
            WebElement parent = tabSpan.findElement(By.xpath("./.."));
            String classAttr = parent.getAttribute("class");
            return classAttr != null && classAttr.contains("current");
        });
    }

    @Step("Проверить, что вкладка 'Начинки' активна")
    public boolean isFillingTabActive() {
        return wait.until(driver -> {
            WebElement tabSpan = driver.findElement(fillingTab);
            WebElement parent = tabSpan.findElement(By.xpath("./.."));
            String classAttr = parent.getAttribute("class");
            return classAttr != null && classAttr.contains("current");
        });
    }
}
