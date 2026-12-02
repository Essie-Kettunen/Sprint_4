package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class OrderPage {

    private final WebDriver driver;

    // Шаг 1: «Для кого самокат»
    private final By firstNameInput = By.xpath(".//input[@placeholder='* Имя']");
    private final By lastNameInput = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroInput = By.xpath(".//input[@placeholder='* Станция метро']");
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Шаг 2: «Про аренду»
    private final By dateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By rentalPeriodDropdown = By.className("Dropdown-placeholder");
    private final By blackColorCheckbox = By.id("black");
    private final By greyColorCheckbox = By.id("grey");
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath(".//div[contains(@class, 'Order_Buttons')]/button[text()='Заказать']");

    // Модальное окно подтверждения и экран успешного заказа
    private final By confirmYesButton = By.xpath(".//div[contains(@class, 'Order_Modal')]//button[text()='Да']");
    private final By orderSuccessHeader = By.xpath(".//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заполнить первую форму «Для кого самокат» и нажать «Далее»
    public void fillCustomerForm(String firstName, String lastName, String address, String metroStation, String phone) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(addressInput).sendKeys(address);

        // Выбор станции метро из выпадающего списка
        driver.findElement(metroInput).click();
        driver.findElement(metroInput).sendKeys(metroStation);
        By metroOption = By.xpath(".//div[@class='select-search__select']//*[text()='" + metroStation + "']");
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(metroOption))
                .click();




        driver.findElement(phoneInput).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    // Заполнить вторую форму «Про аренду» и нажать «Заказать»
    public void fillRentForm(String deliveryDate, String rentalPeriod, String color, String comment) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(dateInput));

        // Ввод даты и закрытие всплывающего календаря клавишей Enter
        driver.findElement(dateInput).sendKeys(deliveryDate);
        driver.findElement(dateInput).sendKeys(Keys.ENTER);

        // Выбор срока аренды из выпадающего списка
        driver.findElement(rentalPeriodDropdown).click();
        By periodOption = By.xpath(".//div[@class='Dropdown-option' and text()='" + rentalPeriod + "']");
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(periodOption))
                .click();

        // Выбор цвета самоката
        if ("black".equalsIgnoreCase(color)) {
            driver.findElement(blackColorCheckbox).click();
        } else if ("grey".equalsIgnoreCase(color)) {
            driver.findElement(greyColorCheckbox).click();
        }

        if (comment != null && !comment.isEmpty()) {
            driver.findElement(commentInput).sendKeys(comment);
        }

        driver.findElement(orderButton).click();
    }

    // Подтвердить заказ в модальном окне («Да»)
    public void confirmOrder() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(confirmYesButton))
                .click();
    }

    // Проверить, появилось ли окно «Заказ оформлен»
    public boolean isOrderSuccessDisplayed() {
        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(orderSuccessHeader))
                .isDisplayed();
    }
}
