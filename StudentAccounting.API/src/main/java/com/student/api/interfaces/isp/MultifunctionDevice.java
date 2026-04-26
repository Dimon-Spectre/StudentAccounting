package com.student.api.interfaces.isp;

/**
 * МФУ - реализует все три интерфейса
 * (использует запятую между интерфейсами)
 */
public class MultifunctionDevice implements IPrinter, IScanner, IFax {

    @Override
    public void print(String document) {
        System.out.println("[МФУ] Печать: " + document);
    }

    @Override
    public void scan(String document) {
        System.out.println("[МФУ] Сканирование: " + document);
    }

    @Override
    public void fax(String document) {
        System.out.println("[МФУ] Отправка факса: " + document);
    }
}