import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageobject.MainPage;
import pageobject.OrderPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest {

    private WebDriver driver;

    private final boolean isTopButton;
    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String deliveryDate;
    private final String rentalPeriod;
    private final String color;
    private final String comment;

    public OrderTest(boolean isTopButton, String firstName, String lastName, String address,
                     String metroStation, String phone, String deliveryDate,
                     String rentalPeriod, String color, String comment) {
        this.isTopButton = isTopButton;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.deliveryDate = deliveryDate;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getOrderData() {
        return new Object[][]{
                // Набор 1: верхняя кнопка «Заказать»
                {true, "Иван", "Иванов", "ул. Ленина, д. 10", "Черкизовская", "+79999999999",
                        "01.12.2026", "сутки", "black", "Позвонить за 10 минут"},
                // Набор 2: нижняя кнопка «Заказать»
                {false, "Петр", "Петров", "пр-т Мира, д. 25, кв. 4", "Сокольники", "89500000000",
                        "03.12.2026", "трое суток", "grey", "Домофон не работает"}
        };
    }

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.acceptCookies();
    }

    @Test
    public void checkCreateOrderSuccess() {
        MainPage mainPage = new MainPage(driver);
        if (isTopButton) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillCustomerForm(firstName, lastName, address, metroStation, phone);
        orderPage.fillRentForm(deliveryDate, rentalPeriod, color, comment);
        orderPage.confirmOrder();

        assertTrue("Окно «Заказ оформлен» не появилось", orderPage.isOrderSuccessDisplayed());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
