import functions.*;
import functions.basic.*;
import functions.meta.*;
import java.io.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование методов TabulatedFunction ===\n");

        // Создаем тестовые данные
        FunctionPoint[] points1 = {
                new FunctionPoint(0.0, 1.0),
                new FunctionPoint(1.0, 3.0),
                new FunctionPoint(2.0, 5.0),
                new FunctionPoint(3.0, 7.0)
        };

        FunctionPoint[] points2 = {
                new FunctionPoint(0.0, 1.0),
                new FunctionPoint(1.0, 3.0),
                new FunctionPoint(2.0, 5.0)
        };

        FunctionPoint[] points3 = {
                new FunctionPoint(0.0, 1.0),
                new FunctionPoint(1.0, 3.0),
                new FunctionPoint(2.0, 5.0),
                new FunctionPoint(3.0, 7.0)
        };

        // Создаем объекты для тестирования
        ArrayTabulatedFunction arrayFunc1 = new ArrayTabulatedFunction(points1);
        ArrayTabulatedFunction arrayFunc2 = new ArrayTabulatedFunction(points2);
        ArrayTabulatedFunction arrayFunc3 = new ArrayTabulatedFunction(points3);

        LinkedListTabulatedFunction linkedFunc1 = new LinkedListTabulatedFunction(points1);
        LinkedListTabulatedFunction linkedFunc2 = new LinkedListTabulatedFunction(points2);
        LinkedListTabulatedFunction linkedFunc3 = new LinkedListTabulatedFunction(points3);

        System.out.println("=== Тестирование метода toString() ===");
        System.out.println("ArrayTabulatedFunction 1: " + arrayFunc1);
        System.out.println("ArrayTabulatedFunction 2: " + arrayFunc2);
        System.out.println("ArrayTabulatedFunction 3: " + arrayFunc3);
        System.out.println();
        System.out.println("LinkedListTabulatedFunction 1: " + linkedFunc1);
        System.out.println("LinkedListTabulatedFunction 2: " + linkedFunc2);
        System.out.println("LinkedListTabulatedFunction 3: " + linkedFunc3);
        System.out.println();

        System.out.println("=== Тестирование метода equals() ===");

        // Сравнение одинаковых объектов одного класса
        System.out.println("1. Сравнение одинаковых ArrayTabulatedFunction:");
        System.out.println("   arrayFunc1.equals(arrayFunc3): " + arrayFunc1.equals(arrayFunc3));
        System.out.println("   arrayFunc3.equals(arrayFunc1): " + arrayFunc3.equals(arrayFunc1));

        System.out.println("\n2. Сравнение одинаковых LinkedListTabulatedFunction:");
        System.out.println("   linkedFunc1.equals(linkedFunc3): " + linkedFunc1.equals(linkedFunc3));
        System.out.println("   linkedFunc3.equals(linkedFunc1): " + linkedFunc3.equals(linkedFunc1));

        System.out.println("\n3. Сравнение разных объектов одного класса:");
        System.out.println("   arrayFunc1.equals(arrayFunc2): " + arrayFunc1.equals(arrayFunc2));
        System.out.println("   linkedFunc1.equals(linkedFunc2): " + linkedFunc1.equals(linkedFunc2));

        System.out.println("\n4. Сравнение одинаковых объектов разных классов:");
        System.out.println("   arrayFunc1.equals(linkedFunc1): " + arrayFunc1.equals(linkedFunc1));
        System.out.println("   linkedFunc1.equals(arrayFunc1): " + linkedFunc1.equals(arrayFunc1));

        System.out.println("\n5. Сравнение разных объектов разных классов:");
        System.out.println("   arrayFunc1.equals(linkedFunc2): " + arrayFunc1.equals(linkedFunc2));
        System.out.println("   linkedFunc2.equals(arrayFunc1): " + linkedFunc2.equals(arrayFunc1));

        System.out.println("\n6. Сравнение с null:");
        System.out.println("   arrayFunc1.equals(null): " + arrayFunc1.equals(null));

        System.out.println("\n7. Сравнение с другим типом объекта:");
        System.out.println("   arrayFunc1.equals(\"строка\"): " + arrayFunc1.equals("строка"));

        System.out.println("\n=== Тестирование метода hashCode() ===");
        System.out.println("ArrayTabulatedFunction 1 hash: " + arrayFunc1.hashCode());
        System.out.println("ArrayTabulatedFunction 2 hash: " + arrayFunc2.hashCode());
        System.out.println("ArrayTabulatedFunction 3 hash: " + arrayFunc3.hashCode());
        System.out.println();
        System.out.println("LinkedListTabulatedFunction 1 hash: " + linkedFunc1.hashCode());
        System.out.println("LinkedListTabulatedFunction 2 hash: " + linkedFunc2.hashCode());
        System.out.println("LinkedListTabulatedFunction 3 hash: " + linkedFunc3.hashCode());

        // Проверка согласованности equals() и hashCode()
        System.out.println("\nПроверка согласованности equals() и hashCode():");
        System.out.println("arrayFunc1.equals(arrayFunc3): " + arrayFunc1.equals(arrayFunc3));
        System.out.println("arrayFunc1.hashCode() == arrayFunc3.hashCode(): " +
                (arrayFunc1.hashCode() == arrayFunc3.hashCode()));

        System.out.println("\nlinkedFunc1.equals(linkedFunc3): " + linkedFunc1.equals(linkedFunc3));
        System.out.println("linkedFunc1.hashCode() == linkedFunc3.hashCode(): " +
                (linkedFunc1.hashCode() == linkedFunc3.hashCode()));

        // Тестирование изменения объекта и его хэш-кода
        System.out.println("\n=== Тестирование изменения хэш-кода ===");
        ArrayTabulatedFunction arrayFunc4 = new ArrayTabulatedFunction(points1.clone());
        LinkedListTabulatedFunction linkedFunc4 = new LinkedListTabulatedFunction(points1.clone());

        System.out.println("Исходный хэш-код arrayFunc4: " + arrayFunc4.hashCode());
        System.out.println("Исходный хэш-код linkedFunc4: " + linkedFunc4.hashCode());

        // Незначительно изменяем одну точку
        try {
            arrayFunc4.setPointY(2, 5.001); // Изменяем на 0.001
            linkedFunc4.setPointY(2, 5.001);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Хэш-код arrayFunc4 после изменения: " + arrayFunc4.hashCode());
        System.out.println("Хэш-код linkedFunc4 после изменения: " + linkedFunc4.hashCode());

        System.out.println("\n=== Тестирование метода clone() ===");

        // Тестирование клонирования ArrayTabulatedFunction
        System.out.println("1. Тестирование ArrayTabulatedFunction.clone():");
        try {
            ArrayTabulatedFunction arrayOriginal = new ArrayTabulatedFunction(points1.clone());
            ArrayTabulatedFunction arrayClone = (ArrayTabulatedFunction) arrayOriginal.clone();

            System.out.println("   Исходный объект: " + arrayOriginal);
            System.out.println("   Клон: " + arrayClone);
            System.out.println("   equals(): " + arrayOriginal.equals(arrayClone));

            // Запоминаем состояние клона до изменения оригинала
            String cloneStateBefore = arrayClone.toString();

            // Изменяем исходный объект
            arrayOriginal.setPointY(1, 100.0);
            System.out.println("\n   После изменения исходного объекта:");
            System.out.println("   Исходный объект (изменён): " + arrayOriginal);
            System.out.println("   Клон (не должен измениться): " + arrayClone);
            System.out.println("   Клон сохранил исходное состояние: " +
                    cloneStateBefore.equals(arrayClone.toString()));
            System.out.println("   equals() после изменения: " + arrayOriginal.equals(arrayClone));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Тестирование клонирования LinkedListTabulatedFunction
        System.out.println("\n2. Тестирование LinkedListTabulatedFunction.clone():");
        try {
            LinkedListTabulatedFunction linkedOriginal = new LinkedListTabulatedFunction(points1.clone());
            LinkedListTabulatedFunction linkedClone = (LinkedListTabulatedFunction) linkedOriginal.clone();

            System.out.println("   Исходный объект: " + linkedOriginal);
            System.out.println("   Клон: " + linkedClone);
            System.out.println("   equals(): " + linkedOriginal.equals(linkedClone));

            // Запоминаем состояние оригинала до изменения клона
            String originalStateBefore = linkedOriginal.toString();

            // Изменяем исходный объект
            linkedOriginal.setPointY(1, 100.0);
            System.out.println("\n   После изменения исходного объекта:");
            System.out.println("   Исходный объект (изменён): " + linkedOriginal);
            System.out.println("   Клон (не должен измениться): " + linkedClone);
            System.out.println("   equals() после изменения: " + linkedOriginal.equals(linkedClone));

            // Проверяем, что изменение клона не влияет на оригинал
            System.out.println("\n   Проверка обратного влияния:");
            linkedClone.setPointY(2, 200.0);
            System.out.println("   После изменения клона:");
            System.out.println("   Исходный объект сохранил состояние: " +
                    originalStateBefore.equals(linkedOriginal.toString()));
            System.out.println("   Клон (изменён): " + linkedClone);
            System.out.println("   equals() после изменения клона: " + linkedOriginal.equals(linkedClone));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Тестирование клонирования через интерфейс
        System.out.println("\n3. Тестирование клонирования через интерфейс TabulatedFunction:");
        try {
            TabulatedFunction func1 = new ArrayTabulatedFunction(points1.clone());
            TabulatedFunction func2 = new LinkedListTabulatedFunction(points1.clone());

            TabulatedFunction clone1 = func1.clone();
            TabulatedFunction clone2 = func2.clone();

            System.out.println("   ArrayTabulatedFunction.clone() через интерфейс:");
            System.out.println("   Исходный: " + func1);
            System.out.println("   Клон: " + clone1);
            System.out.println("   Тип клона: " + clone1.getClass().getSimpleName());
            System.out.println("   equals(): " + func1.equals(clone1));

            System.out.println("\n   LinkedListTabulatedFunction.clone() через интерфейс:");
            System.out.println("   Исходный: " + func2);
            System.out.println("   Клон: " + clone2);
            System.out.println("   Тип клона: " + clone2.getClass().getSimpleName());
            System.out.println("   equals(): " + func2.equals(clone2));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Дополнительный тест: сравнение хэш-кодов после клонирования
        System.out.println("\n=== Дополнительные тесты ===");
        try {
            ArrayTabulatedFunction original = new ArrayTabulatedFunction(points1.clone());
            ArrayTabulatedFunction clone = (ArrayTabulatedFunction) original.clone();

            System.out.println("Хэш-код оригинала: " + original.hashCode());
            System.out.println("Хэш-код клона: " + clone.hashCode());
            System.out.println("Хэш-коды " + (original.hashCode() == clone.hashCode() ? "совпадают" : "разные"));
            System.out.println("equals(): " + original.equals(clone));

            // Тест FunctionPoint.clone()
            System.out.println("\nТест FunctionPoint.clone():");
            FunctionPoint point1 = new FunctionPoint(5.0, 10.0);
            FunctionPoint point2 = point1.clone();
            System.out.println("Исходная точка: " + point1);
            System.out.println("Клон точки: " + point2);
            System.out.println("equals(): " + point1.equals(point2));
            System.out.println("hashCode() равен: " + (point1.hashCode() == point2.hashCode()));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
