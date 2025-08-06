package test;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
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

public class ProfileTest extends BaseTest {
    private final UserApi userApi = new UserApi();
    private String email;
    private final String password = "123456";
    private String token;
    private WebDriverWait wait;

    @Before
    public void createUser() {
        email = UUID.randomUUID() + "@mail.ru";
        token = userApi.register(email, password, "Тест");
        driver.get("https://stellarburgers.nomoreparties.site/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Убедимся, что после логина мы на странице аккаунта
        wait.until(ExpectedConditions.urlContains("/account"));
    }

    @Test
    public void goToProfile() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        wait.until(ExpectedConditions.urlContains("/account"));
        assertTrue(driver.getCurrentUrl().contains("/account"));
    }

    @Test
    public void goToConstructorByButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        wait.until(ExpectedConditions.urlContains("/account"));

        mainPage.clickConstructor();
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        assertEquals("https://stellarburgers.nomoreparties.site/", driver.getCurrentUrl());
    }

    @Test
    public void goToConstructorByLogo() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickPersonalCabinet();
        wait.until(ExpectedConditions.urlContains("/account"));

        mainPage.clickLogo();
        wait.until(ExpectedConditions.urlToBe("https://stellarburgers.nomoreparties.site/"));
        assertEquals("https://stellarburgers.nomoreparties.site/", driver.getCurrentUrl());
    }

    @Test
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
    public void deleteUser() {
        if (token != null && !token.isEmpty()) {
            userApi.delete(token);
        }
    }
}
