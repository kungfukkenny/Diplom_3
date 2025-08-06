package test;

import io.qameta.allure.*;
import org.junit.*;
import static org.junit.Assert.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.LoginPage;
import page.MainPage;
import page.ProfilePage;
import utils.BaseTest;
import utils.UserApi;

import java.time.Duration;
import java.util.UUID;

@Epic("Stellar Burgers UI Tests")
@Feature("Профиль пользователя")
public class RegistrationTest extends BaseTest {
    private final UserApi userApi = new UserApi();
    private String email;
    private final String password = "123456";
    private String token;
    private WebDriverWait wait;

    @Before
    @Step("Создать пользователя и выполнить вход")
    public void createUser() {
        email = UUID.randomUUID() + "@mail.ru";
        token = userApi.register(email, password, "Тест");
        driver.get("https://stellarburgers.nomoreparties.site/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    @Description("Переход в личный кабинет и проверка URL")
    public void goToProfile() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        wait.until(ExpectedConditions.urlContains("/account"));
        assertTrue(driver.getCurrentUrl().contains("/account"));
    }

    @Test
    @Description("Переход из личного кабинета в конструктор с помощью кнопки и проверка URL")
    public void goToConstructorByButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        wait.until(ExpectedConditions.urlContains("/account"));

        mainPage.clickConstructor();
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        assertEquals("https://stellarburgers.nomoreparties.site/", driver.getCurrentUrl());
    }

    @Test
    @Description("Переход из личного кабинета в конструктор с помощью логотипа и проверка URL")
    public void goToConstructorByLogo() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        wait.until(ExpectedConditions.urlContains("/account"));

        mainPage.clickLogo();
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        assertEquals("https://stellarburgers.nomoreparties.site/", driver.getCurrentUrl());
    }

    @Test
    @Description("Клик по кнопке выхода и проверка перехода на страницу логина")
    public void logoutTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        wait.until(ExpectedConditions.urlContains("/account"));

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.clickLogout();

        wait.until(ExpectedConditions.urlContains("/login"));
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @After
    @Step("Удалить пользователя через API")
    public void deleteUser() {
        if (token != null && !token.isEmpty()) {
            userApi.delete(token);
        }
    }
}
