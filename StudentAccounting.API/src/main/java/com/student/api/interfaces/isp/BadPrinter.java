package com.student.api.interfaces.isp;

/**
 * Принтер, который вынужден реализовывать ненужные методы
 */
public class BadPrinter implements IDevice {

    @Override
    public void print(String document) {
        System.out.println("Печать: " + document);
    }

    @Override
    public void scan(String document) {
        // Принтер не умеет сканировать, но метод есть!
        throw new UnsupportedOperationException("Принтер не поддерживает сканирование!");
    }

    @Override
    public void fax(String document) {
        // Принтер не умеет отправлять факсы
        throw new UnsupportedOperationException("Принтер не поддерживает факс!");
    }
}