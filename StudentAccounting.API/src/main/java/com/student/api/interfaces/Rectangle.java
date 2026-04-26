package com.student.api.interfaces;

/**
 * Класс "Прямоугольник"
 */
public class Rectangle implements IDrawable {

    private int width;   // ширина
    private int height;  // высота
    private int x;       // координата левого верхнего угла X
    private int y;       // координата левого верхнего угла Y

    public Rectangle(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }

    @Override
    public void draw() {
        System.out.println("Рисуем прямоугольник " + width + "x" + height +
                " в точке (" + x + ", " + y + ")");
    }
}