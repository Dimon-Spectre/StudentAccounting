package com.student.api.interfaces;

/**
 * Класс "Точка" на плоскости.
 * Реализует интерфейс IMovable - значит, умеет перемещаться.
 */
public class Point implements IMovable {  // implements = "обещаю реализовать методы IMovable"

    // Поля класса (состояние объекта)
    private int x;  // координата X (скрыта от внешнего мира - private)
    private int y;  // координата Y

    /**
     * Конструктор - вызывается при создании объекта
     * @param x начальная координата X
     * @param y начальная координата Y
     */
    public Point(int x, int y) {
        this.x = x;  // this.x - это поле класса, x - это параметр
        this.y = y;
    }

    /**
     * Реализация метода move() из интерфейса IMovable
     * @param x новая координата X
     * @param y новая координата Y
     */
    @Override  // говорит: "я переопределяю метод из интерфейса"
    public void move(int x, int y) {
        this.x = x;  // сохраняем новое значение X
        this.y = y;  // сохраняем новое значение Y
        System.out.println("Точка перемещена на координаты (" + x + ", " + y + ")");
    }

    // Геттеры - методы для получения значений полей
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /**
     * Метод toString() - возвращает текстовое представление объекта
     * Вызывается автоматически при печати объекта
     */
    @Override
    public String toString() {
        return "Point(" + x + ", " + y + ")";
    }
}