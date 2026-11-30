package pageobject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {

    private final WebDriver driver;
    private static final String PAGE_URL = "https://qa-scooter.praktikum-services.ru/";
    // Кнопка закрытия баннера с куками
    private final By cookieButton = By.id("rcc-confirm-button");

    // Верхняя и нижняя кнопки «Заказать»
    private final By topOrderButton = By.xpath(
            ".//div[contains(@class, 'Header_Nav')]/button[text()='Заказать']"
    );

    private final By bottomOrderButton = By.xpath(
            ".//div[contains(@class, 'Home_FinishButton')]/button[text()='Заказать']"
    );

    // Заголовок раздела «Вопросы о важном»
    private final By faqSection = By.xpath(
            ".//div[text()='Вопросы о важном']"
    );

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Открыть главную страницу
    public void open() {
        driver.get(PAGE_URL);
    }

    // Принять куки, если баннер отображается
    public void acceptCookies() {
        if (!driver.findElements(cookieButton).isEmpty()) {
            driver.findElement(cookieButton).click();
        }
    }

    // Нажать верхнюю кнопку «Заказать»
    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    // Проскроллить и нажать нижнюю кнопку «Заказать»
    public void clickBottomOrderButton() {
        WebElement button = driver.findElement(bottomOrderButton);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();", button
        );

        button.click();
    }

    // Проскроллить к блоку «Вопросы о важном»
    public void scrollToFaq() {
        WebElement section = driver.findElement(faqSection);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView();", section
        );
    }

    // Кликнуть по вопросу с указанным индексом
    public void clickQuestion(int index) {
        By questionLocator = By.id("accordion__heading-" + index);

        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(questionLocator))
                .click();
    }

    // Получить текст ответа с указанным индексом
    public String getAnswerText(int index) {
        By answerLocator = By.id("accordion__panel-" + index);

        return new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(answerLocator))
                .getText();
    }
}

