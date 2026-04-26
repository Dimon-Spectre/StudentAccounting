package com.student.api.interfaces.polymorphism;

/**
 * Интерфейс для платёжных систем
 */
public interface IPayable {

    /**
     * Оплатить указанную сумму
     * @param amount сумма к оплате
     */
    void pay(double amount);
}