package com.student.api.interfaces.polymorphism;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Логгер, записывающий сообщения в файл
 */
public class FileLogger implements ILogger {

    private String filePath;  // путь к файлу лога

    /**
     * Конструктор с указанием пути к файлу
     */
    public FileLogger(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Конструктор по умолчанию (файл log.txt)
     */
    public FileLogger() {
        this("log.txt");
    }

    @Override
    public void log(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        // try-with-resources - файл автоматически закроется
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath, true))) {
            writer.println("[FILE] " + timestamp + " - " + message);
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл лога: " + e.getMessage());
        }
    }
}