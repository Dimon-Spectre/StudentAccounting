package com.student.api.interfaces.polymorphism;

/**
 * Обработчик платежей
 */
public class PaymentProcessor {

    /**
     * Принимает любой способ оплаты и обрабатывает платеж
     * @param paymentMethod любой объект, реализующий IPayable
     * @param amount сумма платежа
     */
    public static void processPayment(IPayable paymentMethod, double amount) {
        System.out.println("\n--- Обработка платежа ---");
        paymentMethod.pay(amount);
    }
}