package com.student.api;

// Импортируем все классы, которые будем использовать
import com.student.api.interfaces.*;
import com.student.api.interfaces.isp.*;
import com.student.api.interfaces.polymorphism.*;
import com.student.api.interfaces.shapes.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    // Точка входа в программу
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     ЛАБОРАТОРНАЯ РАБОТА: ИНТЕРФЕЙСЫ В JAVA                ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        testTask1();  // Задание 1
        testTask2();  // Задание 2
        testTask3();  // Задание 3
        testTask4();  // Задание 4

        System.out.println("\n✅ Все тесты выполнены успешно!");
    }

    /**
     * Задание 1: Базовые интерфейсы
     * IMovable, IDrawable, Point, Circle, Rectangle
     */
    static void testTask1() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 1: Базовые интерфейсы");
        System.out.println("=".repeat(60));

        // Тестируем IMovable
        System.out.println("\n→ Тестирование IMovable:");
        Point point = new Point(0, 0);
        System.out.println("Начальная точка: " + point);
        point.move(10, 20);
        System.out.println("После перемещения: " + point);

        // Тестируем IDrawable
        System.out.println("\n→ Тестирование IDrawable:");
        List<IDrawable> shapes = new ArrayList<>();
        shapes.add(new Circle(5.5, 10, 10));
        shapes.add(new Rectangle(15, 10, 5, 5));
        shapes.add(new Circle(3.0, 20, 30));

        DrawingHelper.drawAll(shapes);
    }

    /**
     * Задание 2: Интерфейсы и наследование
     * IShape, I3DShape, CircleShape, RectangleShape, Cube
     */
    static void testTask2() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 2: Интерфейсы и наследование");
        System.out.println("=".repeat(60));

        // 2D фигуры
        System.out.println("\n→ 2D Фигуры:");
        ShapeHelper.printShapeInfo(new CircleShape(5));
        ShapeHelper.printShapeInfo(new RectangleShape(10, 20));

        // 3D фигура
        System.out.println("\n→ 3D Фигура:");
        Cube cube = new Cube(3);
        System.out.printf("Объём куба: %.2f куб. ед.%n", cube.getVolume());
        ShapeHelper.printShapeInfo(cube);
    }

    /**
     * Задание 3: Принцип разделения интерфейсов (ISP)
     */
    static void testTask3() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 3: Сегрегация интерфейсов (ISP)");
        System.out.println("=".repeat(60));

        System.out.println("\n→ Хороший пример (разделённые интерфейсы):");

        SimplePrinter printer = new SimplePrinter();
        SimpleScanner scanner = new SimpleScanner();
        MultifunctionDevice mfd = new MultifunctionDevice();

        System.out.println("\n--- Работа принтера ---");
        printer.print("Документ.pdf");

        System.out.println("\n--- Работа сканера ---");
        scanner.scan("Фото.jpg");

        System.out.println("\n--- Работа МФУ ---");
        mfd.print("Отчёт.doc");
        mfd.scan("Договор.pdf");
        mfd.fax("Счёт.pdf");

        System.out.println("\n→ Плохой пример (толстый интерфейс):");
        System.out.println("(Раскомментируйте код ниже, чтобы увидеть ошибку)");

        // Раскомментируйте строки ниже, чтобы увидеть проблему толстого интерфейса:
        // BadPrinter badPrinter = new BadPrinter();
        // badPrinter.scan("test.pdf"); // Выбросит исключение!
    }

    /**
     * Задание 4: Полиморфизм интерфейсов
     * IPayable, ILogger и их реализации
     */
    static void testTask4() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 4: Полиморфизм интерфейсов");
        System.out.println("=".repeat(60));

        // Тестирование платёжных систем
        System.out.println("\n→ Платёжные системы:");
        CreditCard card = new CreditCard("1234-5678-9012-3456", "Иван Петров");
        Cash cash = new Cash();

        PaymentProcessor.processPayment(card, 1500.50);
        PaymentProcessor.processPayment(cash, 500.00);

        // Тестирование логгеров
        System.out.println("\n→ Логгеры:");

        System.out.println("\n--- Консольный логгер ---");
        Worker.doWork(new ConsoleLogger());

        System.out.println("\n--- Файловый логгер ---");
        Worker.doWork(new FileLogger("application.log"));
        System.out.println("Сообщения записаны в файл 'application.log'");
    }
}