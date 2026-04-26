package com.student.api.interfaces.isp;

/**
 * Простой принтер - реализует только печать
 */
public class SimplePrinter implements IPrinter {

    @Override
    public void print(String document) {
        System.out.println("[ПРИНТЕР] Печать документа: " + document);
    }
}