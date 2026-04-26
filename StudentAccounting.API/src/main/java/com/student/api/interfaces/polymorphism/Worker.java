package com.student.api.interfaces.polymorphism;

/**
 * Класс, демонстрирующий работу с логгерами
 */
public class Worker {

    /**
     * Выполняет работу и логирует все действия
     * @param logger любой логгер (консольный или файловый)
     */
    public static void doWork(ILogger logger) {
        logger.log("Начало выполнения работы");
        logger.log("Выполняется важная операция...");

        // Имитация длительной работы (пауза 0.5 секунды)
        try {
            Thread.sleep(500);  // спим 500 миллисекунд
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        logger.log("Работа завершена успешно");
    }
}