package com.student.api.interfaces.polymorphism;

/**
 * Интерфейс для логирования
 */
public interface ILogger {

    /**
     * Записать сообщение в лог
     * @param message сообщение
     */
    void log(String message);
}