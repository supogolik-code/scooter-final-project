package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {

    private final WebDriver driver;

    // Кнопка принятия cookies
    private final By cookieButton = By.id("rcc-confirm-button");

    // Верхняя кнопка «Заказать»
    private final By topOrderButton = By.xpath("(.//button[text()='Заказать'])[1]");

    // Нижняя кнопка «Заказать»
    private final By bottomOrderButton = By.xpath("(.//button[text()='Заказать'])[2]");

    // Вопрос в блоке «Вопросы о важном»
    private By questionButton(int index) {
        return By.id("accordion__heading-" + index);
    }

    // Ответ в блоке «Вопросы о важном»
    private By answerPanel(int index) {
        return By.id("accordion__panel-" + index);
    }

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void acceptCookiesIfVisible() {
        try {
            WebElement button = new WebDriverWait(driver, 3)
                    .until(ExpectedConditions.elementToBeClickable(cookieButton));
            button.click();
        } catch (Exception ignored) {
            // Если баннер cookies не появился, тест продолжается
        }
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        WebElement button = driver.findElement(bottomOrderButton);
        scrollToElement(button);
        button.click();
    }

    public void clickOrderButton(String buttonPlace) {
        if ("top".equals(buttonPlace)) {
            clickTopOrderButton();
        } else if ("bottom".equals(buttonPlace)) {
            clickBottomOrderButton();
        } else {
            throw new IllegalArgumentException("Неизвестная кнопка заказа: " + buttonPlace);
        }
    }

    public void clickQuestion(int index) {
        WebElement question = driver.findElement(questionButton(index));
        scrollToElement(question);
        question.click();
    }

    public String getAnswerText(int index) {
        WebElement answer = new WebDriverWait(driver, 5)
                .until(ExpectedConditions.visibilityOfElementLocated(answerPanel(index)));
        return answer.getText();
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
    }
}
