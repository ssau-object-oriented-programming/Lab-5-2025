import functions.*;
import functions.basic.*;
import functions.meta.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== ТЕСТИРОВАНИЕ ПЕРЕОПРЕДЕЛЕННЫХ МЕТОДОВ OBJECT ===");
            testObjectMethods();

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void testObjectMethods() {
        System.out.println("\n=== ТЕСТИРОВАНИЕ FUNCTIONPOINT ===");
        testFunctionPointMethods();

        System.out.println("\n=== ТЕСТИРОВАНИЕ ARRAY TABULATED FUNCTION ===");
        testArrayTabulatedFunctionMethods();

        System.out.println("\n=== ТЕСТИРОВАНИЕ LINKED LIST TABULATED FUNCTION ===");
        testLinkedListTabulatedFunctionMethods();

        System.out.println("\n=== СРАВНЕНИЕ РАЗНЫХ РЕАЛИЗАЦИЙ ===");
        testDifferentImplementations();

        System.out.println("\n=== ТЕСТИРОВАНИЕ КЛОНИРОВАНИЯ ===");
        testCloning();
    }

    private static void testFunctionPointMethods() {
        FunctionPoint point1 = new FunctionPoint(1.5, 2.7);
        FunctionPoint point2 = new FunctionPoint(1.5, 2.7);
        FunctionPoint point3 = new FunctionPoint(1.5, 2.8);
        FunctionPoint point4 = new FunctionPoint(1.6, 2.7);

        System.out.println("Точка 1: " + point1);
        System.out.println("Точка 2: " + point2);
        System.out.println("Точка 3: " + point3);
        System.out.println("Точка 4: " + point4);

        System.out.println("\n--- Тестирование equals() ---");
        System.out.println("point1.equals(point2): " + point1.equals(point2));
        System.out.println("point1.equals(point3): " + point1.equals(point3));
        System.out.println("point1.equals(point4): " + point1.equals(point4));
        System.out.println("point1.equals(null): " + point1.equals(null));
        System.out.println("point1.equals(\"строка\"): " + point1.equals("строка"));

        System.out.println("\n--- Тестирование hashCode() ---");
        System.out.println("point1.hashCode(): " + point1.hashCode());
        System.out.println("point2.hashCode(): " + point2.hashCode());
        System.out.println("point3.hashCode(): " + point3.hashCode());
        System.out.println("point4.hashCode(): " + point4.hashCode());

        System.out.println("Хэши одинаковых точек равны: " + (point1.hashCode() == point2.hashCode()));
        System.out.println("Хэши разных точек различны: " + (point1.hashCode() != point3.hashCode()));

        System.out.println("\n--- Тестирование clone() ---");
        FunctionPoint clonedPoint = (FunctionPoint) point1.clone();
        System.out.println("Исходная точка: " + point1);
        System.out.println("Клонированная точка: " + clonedPoint);
        System.out.println("Это один и тот же объект? " + (point1 == clonedPoint));
        System.out.println("Они равны по equals? " + point1.equals(clonedPoint));

        point1.setX(10.0);
        point1.setY(20.0);
        System.out.println("После изменения исходной точки:");
        System.out.println("Исходная: " + point1);
        System.out.println("Клон: " + clonedPoint);
        System.out.println("Клон не изменился: " + (clonedPoint.getX() == 1.5 && clonedPoint.getY() == 2.7));
    }

    private static void testArrayTabulatedFunctionMethods() {
        FunctionPoint[] points1 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };

        FunctionPoint[] points2 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };

        FunctionPoint[] points3 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3.1),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };

        FunctionPoint[] points4 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3),
                new FunctionPoint(2, 5)
        };

        ArrayTabulatedFunction func1 = new ArrayTabulatedFunction(points1);
        ArrayTabulatedFunction func2 = new ArrayTabulatedFunction(points2);
        ArrayTabulatedFunction func3 = new ArrayTabulatedFunction(points3);
        ArrayTabulatedFunction func4 = new ArrayTabulatedFunction(points4);

        System.out.println("Функция 1: " + func1);
        System.out.println("Функция 2: " + func2);
        System.out.println("Функция 3: " + func3);
        System.out.println("Функция 4: " + func4);

        System.out.println("\n--- Тестирование equals() ---");
        System.out.println("func1.equals(func2): " + func1.equals(func2));
        System.out.println("func1.equals(func3): " + func1.equals(func3));
        System.out.println("func1.equals(func4): " + func1.equals(func4));
        System.out.println("func1.equals(null): " + func1.equals(null));
        System.out.println("func1.equals(\"строка\"): " + func1.equals("строка"));

        System.out.println("\n--- Тестирование hashCode() ---");
        System.out.println("func1.hashCode(): " + func1.hashCode());
        System.out.println("func2.hashCode(): " + func2.hashCode());
        System.out.println("func3.hashCode(): " + func3.hashCode());
        System.out.println("func4.hashCode(): " + func4.hashCode());

        System.out.println("Хэши одинаковых функций равны: " + (func1.hashCode() == func2.hashCode()));
        System.out.println("Хэши разных функций различны: " + (func1.hashCode() != func3.hashCode()));

        System.out.println("\n--- Тестирование граничных значений ---");
        FunctionPoint[] points5 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3 + 1e-11),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };
        ArrayTabulatedFunction func5 = new ArrayTabulatedFunction(points5);
        System.out.println("func1.equals(func5) с погрешностью 1e-11: " + func1.equals(func5));
    }

    private static void testLinkedListTabulatedFunctionMethods() {
        FunctionPoint[] points1 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };

        FunctionPoint[] points2 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };

        FunctionPoint[] points3 = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3.1),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };

        LinkedListTabulatedFunction func1 = new LinkedListTabulatedFunction(points1);
        LinkedListTabulatedFunction func2 = new LinkedListTabulatedFunction(points2);
        LinkedListTabulatedFunction func3 = new LinkedListTabulatedFunction(points3);

        System.out.println("Функция 1: " + func1);
        System.out.println("Функция 2: " + func2);
        System.out.println("Функция 3: " + func3);

        System.out.println("\n--- Тестирование equals() ---");
        System.out.println("func1.equals(func2): " + func1.equals(func2));
        System.out.println("func1.equals(func3): " + func1.equals(func3));
        System.out.println("func1.equals(null): " + func1.equals(null));

        System.out.println("\n--- Тестирование hashCode() ---");
        System.out.println("func1.hashCode(): " + func1.hashCode());
        System.out.println("func2.hashCode(): " + func2.hashCode());
        System.out.println("func3.hashCode(): " + func3.hashCode());

        System.out.println("Хэши одинаковых функций равны: " + (func1.hashCode() == func2.hashCode()));
        System.out.println("Хэши разных функций различны: " + (func1.hashCode() != func3.hashCode()));
    }

    private static void testDifferentImplementations() {
        FunctionPoint[] points = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        ArrayTabulatedFunction arrayFunc = new ArrayTabulatedFunction(points);
        LinkedListTabulatedFunction listFunc = new LinkedListTabulatedFunction(points);

        System.out.println("Array функция: " + arrayFunc);
        System.out.println("List функция: " + listFunc);

        System.out.println("\n--- Сравнение разных реализаций ---");
        System.out.println("arrayFunc.equals(listFunc): " + arrayFunc.equals(listFunc));
        System.out.println("listFunc.equals(arrayFunc): " + listFunc.equals(arrayFunc));

        System.out.println("\n--- Хэш-коды разных реализаций ---");
        System.out.println("arrayFunc.hashCode(): " + arrayFunc.hashCode());
        System.out.println("listFunc.hashCode(): " + listFunc.hashCode());
        System.out.println("Хэш-коды равны для одинаковых данных: " + (arrayFunc.hashCode() == listFunc.hashCode()));

        System.out.println("\n--- Тестирование с разными данными ---");
        FunctionPoint[] differentPoints = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 2), // Измененное значение
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        LinkedListTabulatedFunction differentListFunc = new LinkedListTabulatedFunction(differentPoints);
        System.out.println("arrayFunc.equals(differentListFunc): " + arrayFunc.equals(differentListFunc));
    }

    private static void testCloning() {
        System.out.println("=== ТЕСТИРОВАНИЕ ГЛУБОКОГО КЛОНИРОВАНИЯ ===");

        FunctionPoint[] points = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3),
                new FunctionPoint(2, 5),
                new FunctionPoint(3, 7)
        };

        ArrayTabulatedFunction originalArray = new ArrayTabulatedFunction(points);
        ArrayTabulatedFunction clonedArray = (ArrayTabulatedFunction) originalArray.clone();

        System.out.println("Исходная array функция: " + originalArray);
        System.out.println("Клонированная array функция: " + clonedArray);

        try {
            originalArray.setPointY(1, 100);

        } catch (Exception e) {
            System.out.println("Ошибка при изменении точки: " + e.getMessage());
        }

        System.out.println("\nПосле изменения исходной array функции:");
        System.out.println("Исходная: " + originalArray);
        System.out.println("Клон: " + clonedArray);

        boolean arrayCloneCorrect = clonedArray.getPointY(1) == 3;
        System.out.println("Array клон не изменился: " + arrayCloneCorrect);

        LinkedListTabulatedFunction originalList = new LinkedListTabulatedFunction(points);
        LinkedListTabulatedFunction clonedList = (LinkedListTabulatedFunction) originalList.clone();

        System.out.println("\nИсходная list функция: " + originalList);
        System.out.println("Клонированная list функция: " + clonedList);

        try {
            originalList.setPointY(1, 200);
        } catch (Exception e) {
            System.out.println("Ошибка при изменении точки: " + e.getMessage());
        }

        System.out.println("\nПосле изменения исходной list функции:");
        System.out.println("Исходная: " + originalList);
        System.out.println("Клон: " + clonedList);

        boolean listCloneCorrect = clonedList.getPointY(1) == 3;
        System.out.println("List клон не изменился: " + listCloneCorrect);

        System.out.println("\n--- Проверка независимости клонов ---");
        try {
            clonedArray.setPointY(0, 999);
            clonedList.setPointY(0, 888);
        } catch (Exception e) {
            System.out.println("Ошибка при изменении клонов: " + e.getMessage());
        }

        System.out.println("После изменения клонов:");
        System.out.println("Исходная array Y[0]: " + originalArray.getPointY(0));
        System.out.println("Клон array Y[0]: " + clonedArray.getPointY(0));
        System.out.println("Исходная list Y[0]: " + originalList.getPointY(0));
        System.out.println("Клон list Y[0]: " + clonedList.getPointY(0));

        boolean independentArray = originalArray.getPointY(0) != clonedArray.getPointY(0);
        boolean independentList = originalList.getPointY(0) != clonedList.getPointY(0);
        System.out.println("Array клоны независимы: " + independentArray);
        System.out.println("List клоны независимы: " + independentList);

        System.out.println("\n=== ИТОГИ ТЕСТИРОВАНИЯ КЛОНИРОВАНИЯ ===");
        System.out.println("ArrayTabulatedFunction: " + (arrayCloneCorrect && independentArray ? "ПРОЙДЕН" : "НЕ ПРОЙДЕН"));
        System.out.println("LinkedListTabulatedFunction: " + (listCloneCorrect && independentList ? "ПРОЙДЕН" : "НЕ ПРОЙДЕН"));
    }
}