package test;

import io.qameta.allure.*;
import org.junit.*; // JUnit 4
import page.MainPage;
import utils.BaseTest;

@Epic("Stellar Burgers UI Tests")
@Feature("Тестирование вкладок конструктора")
public class ConstructorTabsTest extends BaseTest {

    @Before
    @Step("Открыть главную страницу Stellar Burgers")
    public void openMainPage() {
        driver.get("https://stellarburgers.nomoreparties.site");
    }

    @Test
    @Step("Проверка активации вкладки 'Булки'")
    @Description("Нажатие на вкладку 'Булки' и проверка, что она становится активной")
    public void bunsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickBunTab();
        Assert.assertTrue("Вкладка 'Булки' должна быть активна", mainPage.isBunTabActive());
    }

    @Test
    @Step("Проверка активации вкладки 'Соусы'")
    @Description("Нажатие на вкладку 'Соусы' и проверка, что она становится активной")
    public void saucesTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSauceTab();
        Assert.assertTrue("Вкладка 'Соусы' должна быть активна", mainPage.isSauceTabActive());
    }

    @Test
    @Step("Проверка активации вкладки 'Начинки'")
    @Description("Нажатие на вкладку 'Начинки' и проверка, что она становится активной")
    public void fillingsTabTest() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickFillingTab();
        Assert.assertTrue("Вкладка 'Начинки' должна быть активна", mainPage.isFillingTabActive());
    }
}
