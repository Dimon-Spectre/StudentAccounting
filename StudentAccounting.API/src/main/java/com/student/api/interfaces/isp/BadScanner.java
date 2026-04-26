package com.student.api.interfaces.isp;

/**
 * Сканер, который вынужден реализовывать ненужные методы
 */
public class BadScanner implements IDevice {

    @Override
    public void print(String document) {
        throw new UnsupportedOperationException("Сканер не поддерживает печать!");
    }

    @Override
    public void scan(String document) {
        System.out.println("Сканирование: " + document);
    }

    @Override
    public void fax(String document) {
        throw new UnsupportedOperationException("Сканер не поддерживает факс!");
    }
}