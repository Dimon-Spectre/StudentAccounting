package com.student.api.interfaces;

import java.util.List;  // импортируем класс List (список)

/**
 * Вспомогательный класс для рисования коллекции фигур
 */
public class DrawingHelper {

    /**
     * Статический метод - не требует создания объекта DrawingHelper
     * Принимает список любых объектов, реализующих IDrawable
     *
     * @param shapes список фигур для рисования
     */
    public static void drawAll(List<IDrawable> shapes) {
        System.out.println("\n--- Рисуем все фигуры ---");

        // Цикл for-each: для каждой фигуры в списке
        for (IDrawable shape : shapes) {
            shape.draw();  // вызываем метод draw() у каждой фигуры
        }
    }
}