package com.student.api.interfaces.polymorphism;

/**
 * Оплата кредитной картой
 */
public class CreditCard implements IPayable {

    private String cardNumber;  // номер карты
    private String cardHolder;  // владелец карты

    public CreditCard(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("Оплата кредитной картой %s (держатель: %s): %.2f руб.%n",
                cardNumber, cardHolder, amount);
    }
}