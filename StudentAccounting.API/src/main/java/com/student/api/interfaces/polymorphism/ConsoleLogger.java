package com.student.api.interfaces.polymorphism;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Логгер, выводящий сообщения в консоль
 */
public class ConsoleLogger implements ILogger {

    @Override
    public void log(String message) {
        // Получаем текущее время
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("[CONSOLE] " + timestamp + " - " + message);
    }
}