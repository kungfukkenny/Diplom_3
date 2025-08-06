package test;

import io.qameta.allure.*;
import org.junit.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.LoginPage;
import page.MainPage;
import utils.BaseTest;
import utils.UserApi;

import java.time.Duration;
import java.util.UUID;

@Epic("Stellar Burgers UI Tests")
@Feature("Авторизация пользователя")
public class LoginTest extends BaseTest {
    private UserApi userApi = new UserApi();
    private String email;
    private final String password = "123456";
    private String token;

    private WebDriverWait wait;

    @Before
    @Step("Создать пользователя через API")
    public void createUser() {
        email = UUID.randomUUID() + "@mail.ru";
        token = userApi.register(email, password, "Тест");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    @Step("Логин с главной страницы")
    @Description("Переход на главную страницу, клик по кнопке входа и авторизация")
    public void loginFromMainPage() {
        driver.get("https://stellarburgers.nomoreparties.site");
        MainPage mainPage = new MainPage(driver);
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        // Ждем, что появился элемент личного кабинета или другой маркер успешного входа
        wait.until(ExpectedConditions.urlContains("/account"));
        Assert.assertTrue("Ожидался переход на страницу аккаунта", driver.getCurrentUrl().contains("/account"));
    }

    @Test
    @Step("Логин с личного кабинета")
    @Description("Переход на главную страницу, переход в личный кабинет и авторизация")
    public void loginFromPersonalCabinet() {
        driver.get("https://stellarburgers.nomoreparties.site");
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        wait.until(ExpectedConditions.urlContains("/account"));
        Assert.assertTrue("Ожидался переход на страницу аккаунта", driver.getCurrentUrl().contains("/account"));
    }

    @Test
    @Step("Логин с формы регистрации")
    @Description("Переход на страницу регистрации и авторизация")
    public void loginFromRegisterForm() {
        driver.get("https://stellarburgers.nomoreparties.site/register");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        wait.until(ExpectedConditions.urlContains("/account"));
        Assert.assertTrue("Ожидался переход на страницу аккаунта", driver.getCurrentUrl().contains("/account"));
    }

    @Test
    @Step("Логин с формы восстановления пароля")
    @Description("Переход на страницу восстановления пароля и авторизация")
    public void loginFromResetPasswordForm() {
        driver.get("https://stellarburgers.nomoreparties.site/forgot-password");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        wait.until(ExpectedConditions.urlContains("/account"));
        Assert.assertTrue("Ожидался переход на страницу аккаунта", driver.getCurrentUrl().contains("/account"));
    }

    @After
    @Step("Удалить пользователя через API")
    public void deleteUser() {
        if (token != null && !token.isEmpty()) {
            userApi.delete(token);
        }
    }
}
