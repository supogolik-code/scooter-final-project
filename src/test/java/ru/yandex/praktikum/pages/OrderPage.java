package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {

    private final WebDriver driver;

    // Поле «Имя»
    private final By nameInput = By.xpath(".//input[@placeholder='* Имя']");

    // Поле «Фамилия»
    private final By surnameInput = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле «Адрес»
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле «Станция метро»
    private final By metroInput = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле «Телефон»
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка «Далее»
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Поле «Когда привезти самокат»
    private final By dateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Выпадающий список «Срок аренды»
    private final By rentPeriodDropdown = By.className("Dropdown-placeholder");

    // Поле «Комментарий для курьера»
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка «Заказать» на форме заказа
    private final By orderButton = By.xpath(".//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");

    // Кнопка подтверждения «Да»
    private final By confirmButton = By.xpath(".//button[text()='Да']");

    // Заголовок поп-апа успешного заказа
    private final By successOrderHeader = By.xpath(".//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillPersonalData(String name, String surname, String address, String metroStation, String phone) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(surnameInput).sendKeys(surname);
        driver.findElement(addressInput).sendKeys(address);
        selectMetroStation(metroStation);
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void fillRentData(String date, String rentPeriod, String color, String comment) {
        setDate(date);
        selectRentPeriod(rentPeriod);
        selectColor(color);
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickOrderButton() {
        new WebDriverWait(driver, 5)
                .until(ExpectedConditions.elementToBeClickable(orderButton));
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        new WebDriverWait(driver, 5)
                .until(ExpectedConditions.elementToBeClickable(confirmButton));
        driver.findElement(confirmButton).click();
    }

    public boolean isSuccessOrderPopupDisplayed() {
        return new WebDriverWait(driver, 10)
                .until(ExpectedConditions.visibilityOfElementLocated(successOrderHeader))
                .isDisplayed();
    }

    private void selectMetroStation(String metroStation) {
        driver.findElement(metroInput).click();
        By station = By.xpath(".//div[text()='" + metroStation + "']");
        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(station));
        driver.findElement(station).click();
    }

    private void setDate(String date) {
        WebElement dateField = driver.findElement(dateInput);
        dateField.sendKeys(date);
        dateField.sendKeys(Keys.ENTER);
    }

    private void selectRentPeriod(String rentPeriod) {
        driver.findElement(rentPeriodDropdown).click();
        By period = By.xpath(".//div[text()='" + rentPeriod + "']");
        new WebDriverWait(driver, 5).until(ExpectedConditions.elementToBeClickable(period));
        driver.findElement(period).click();
    }

    private void selectColor(String color) {
        driver.findElement(By.id(color)).click();
    }
}
