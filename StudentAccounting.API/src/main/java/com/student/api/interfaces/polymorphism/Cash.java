package com.student.api.interfaces.polymorphism;

/**
 * Оплата наличными
 */
public class Cash implements IPayable {

    @Override
    public void pay(double amount) {
        System.out.printf("Оплата наличными: %.2f руб.%n", amount);
    }
}