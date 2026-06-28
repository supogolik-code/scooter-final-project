package ru.yandex.praktikum.tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.OrderPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderTest extends BaseTest {

    private final String orderButtonPlace;
    private final String name;
    private final String surname;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String date;
    private final String rentPeriod;
    private final String color;
    private final String comment;

    public OrderTest(String orderButtonPlace,
                     String name,
                     String surname,
                     String address,
                     String metroStation,
                     String phone,
                     String date,
                     String rentPeriod,
                     String color,
                     String comment) {
        this.orderButtonPlace = orderButtonPlace;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.date = date;
        this.rentPeriod = rentPeriod;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getOrderData() {
        return new Object[][]{
                {"top", "Иван", "Иванов", "Москва, улица Ленина, дом 1", "Черкизовская", "+79991234567", "01.08.2026", "сутки", "black", "Позвонить за час"},
                {"bottom", "Пётр", "Петров", "Москва, улица Пушкина, дом 10", "Сокольники", "+79997654321", "02.08.2026", "двое суток", "grey", "Домофон 123"}
        };
    }

    @Test
    public void checkPositiveOrderFlow() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickOrderButton(orderButtonPlace);

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillPersonalData(name, surname, address, metroStation, phone);
        orderPage.clickNextButton();
        orderPage.fillRentData(date, rentPeriod, color, comment);
        orderPage.clickOrderButton();
        orderPage.confirmOrder();

        assertTrue("Не появилось окно с сообщением об успешном создании заказа", orderPage.isSuccessOrderPopupDisplayed());
    }
}
