package com.student.api.interfaces.isp;

/**
 * ПЛОХОЙ ПРИМЕР: "толстый" интерфейс
 * Объединяет все возможные функции устройства
 */
public interface IDevice {
    void print(String document);
    void scan(String document);
    void fax(String document);
}