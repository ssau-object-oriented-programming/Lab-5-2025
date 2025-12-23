package main;

import functions.*;

public class Main {

    public static void main(String[] args) {

        testFunctionPoint();
        testToString();
        testEquals();
        testHashCode();
        testClone();

        System.out.println("===== Тестирование завершено =====");
    }

    //FunctionPoint
    private static void testFunctionPoint() {
        System.out.println("=== FunctionPoint ===");

        FunctionPoint p1 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p2 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p3 = new FunctionPoint(1.0, 2.001);

        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);
        System.out.println("p3 = " + p3);

        System.out.println("p1.equals(p2) = " + p1.equals(p2));
        System.out.println("p1.equals(p3) = " + p1.equals(p3));

        System.out.println("p1.hashCode() = " + p1.hashCode());
        System.out.println("p2.hashCode() = " + p2.hashCode());
        System.out.println("p3.hashCode() = " + p3.hashCode());

        FunctionPoint pClone = p1.clone();
        p1.setY(100);

        System.out.println("После изменения p1:");
        System.out.println("p1     = " + p1);
        System.out.println("pClone = " + pClone);
        System.out.println();
    }

    //toString()
    private static void testToString() {
        System.out.println("=== Проверка toString() ===");

        TabulatedFunction array =
                new ArrayTabulatedFunction(0, 2,
                        new double[]{1.0, 2.0, 3.0});

        TabulatedFunction list =
                new LinkedListTabulatedFunction(new FunctionPoint[]{
                        new FunctionPoint(0, 1.0),
                        new FunctionPoint(1, 2.0),
                        new FunctionPoint(2, 3.0)
                });

        System.out.println("ArrayTabulatedFunction  = " + array);
        System.out.println("LinkedListTabulatedFunction = " + list);
        System.out.println();
    }

    // Проверка equals()
    private static void testEquals() {
        System.out.println("=== Проверка equals() ===");

        TabulatedFunction array =
                new ArrayTabulatedFunction(0, 2,
                        new double[]{1.0, 2.0, 3.0});

        TabulatedFunction list =
                new LinkedListTabulatedFunction(new FunctionPoint[]{
                        new FunctionPoint(0, 1.0),
                        new FunctionPoint(1, 2.0),
                        new FunctionPoint(2, 3.0)
                });

        System.out.println("array = " + array);
        System.out.println("list  = " + list);

        System.out.println("array.equals(list) = " + array.equals(list));
        System.out.println("list.equals(array) = " + list.equals(array));

        System.out.println("\nИзменяем одну точку в list:");
        list.setPointY(1, 2.01);

        System.out.println("array = " + array);
        System.out.println("list  = " + list);

        System.out.println("array.equals(list) = " + array.equals(list));
        System.out.println("list.equals(array) = " + list.equals(array));
        System.out.println();
    }

    // Проверка hashCode()
    private static void testHashCode() {
        System.out.println("=== Проверка hashCode() ===");

        TabulatedFunction f1 =
                new ArrayTabulatedFunction(0, 2,
                        new double[]{1.0, 2.0, 3.0});

        TabulatedFunction f2 =
                new LinkedListTabulatedFunction(new FunctionPoint[]{
                        new FunctionPoint(0, 1.0),
                        new FunctionPoint(1, 2.0),
                        new FunctionPoint(2, 3.0)
                });

        System.out.println("f1 = " + f1);
        System.out.println("f2 = " + f2);

        int h1 = f1.hashCode();
        int h2 = f2.hashCode();

        System.out.println("f1.hashCode() = " + h1);
        System.out.println("f2.hashCode() = " + h2);
        System.out.println("hashCodes equal = " + (h1 == h2));

        System.out.println("\nИзменяем одну точку в f2:");
        f2.setPointY(1, 2.01);

        System.out.println("f1 = " + f1);
        System.out.println("f2 = " + f2);

        int h2new = f2.hashCode();

        System.out.println("f1.hashCode() = " + h1);
        System.out.println("f2.hashCode() = " + h2new);
        System.out.println("hashCodes equal = " + (h1 == h2new));
        System.out.println();
    }

    // Проверка clone()
    private static void testClone() {
        System.out.println("=== Проверка clone() ===");

        TabulatedFunction original =
                new LinkedListTabulatedFunction(new FunctionPoint[]{
                        new FunctionPoint(0, 1.0),
                        new FunctionPoint(1, 2.0),
                        new FunctionPoint(2, 3.0)
                });

        TabulatedFunction clone = original.clone();

        System.out.println("Оригинал = " + original);
        System.out.println("Клон     = " + clone);

        original.setPointY(0, 999);

        System.out.println("\nПосле изменения оригинала:");
        System.out.println("Оригинал = " + original);
        System.out.println("Клон     = " + clone);

        System.out.println("original.equals(clone) = " + original.equals(clone));
        System.out.println();
    }
}
