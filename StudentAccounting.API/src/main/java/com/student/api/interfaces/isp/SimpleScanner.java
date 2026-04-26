package com.student.api.interfaces.isp;

/**
 * Простой сканер - реализует только сканирование
 */
public class SimpleScanner implements IScanner {

    @Override
    public void scan(String document) {
        System.out.println("[СКАНЕР] Сканирование документа: " + document);
    }
}