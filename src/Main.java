import functions.*;
import functions.basic.*;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА №5 ===");
        System.out.println("ПЕРЕОПРЕДЕЛЕНИЕ МЕТОДОВ КЛАССА Object\n");

        System.out.println("=".repeat(60));
        System.out.println("ЗАДАНИЕ 1: ТЕСТИРОВАНИЕ FunctionPoint");
        System.out.println("=".repeat(60));
        testFunctionPoint();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 2: ТЕСТИРОВАНИЕ ArrayTabulatedFunction");
        System.out.println("=".repeat(60));
        testArrayTabulatedFunction();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 3: ТЕСТИРОВАНИЕ LinkedListTabulatedFunction");
        System.out.println("=".repeat(60));
        testLinkedListTabulatedFunction();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 4: КРОСС-СРАВНЕНИЕ РАЗНЫХ ТИПОВ ФУНКЦИЙ");
        System.out.println("=".repeat(60));
        testCrossComparison();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ЗАДАНИЕ 5: ТЕСТИРОВАНИЕ ГЛУБОКОГО КЛОНИРОВАНИЯ");
        System.out.println("=".repeat(60));
        testCloneDeepCopy();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("ДОПОЛНИТЕЛЬНЫЕ ТЕСТЫ");
        System.out.println("=".repeat(60));
        testEdgeCases();


    }

    private static void testFunctionPoint() {
        System.out.println("1.1 Тестирование метода toString():");
        FunctionPoint p1 = new FunctionPoint(1.5, 2.5);
        FunctionPoint p2 = new FunctionPoint(-3.14, 0.0);
        System.out.println("   p1 = " + p1.toString());
        System.out.println("   p2 = " + p2.toString());
        System.out.println("   Ожидаемый формат: (x; y)");

        System.out.println("\n1.2 Тестирование метода equals():");
        FunctionPoint p3 = new FunctionPoint(1.5, 2.5);
        FunctionPoint p4 = new FunctionPoint(1.5000001, 2.5000001);
        FunctionPoint p5 = new FunctionPoint(1.5, 2.6);

        System.out.println("   p1.equals(p3): " + p1.equals(p3) + " (должно быть true)");
        System.out.println("   p1.equals(p4): " + p1.equals(p4) + " (должно быть false, небольшие отличия)");
        System.out.println("   p1.equals(p5): " + p1.equals(p5) + " (должно быть false, разные y)");
        System.out.println("   p1.equals(null): " + p1.equals(null) + " (должно быть false)");
        System.out.println("   p1.equals(\"строка\"): " + p1.equals("строка") + " (должно быть false)");

        System.out.println("\n1.3 Тестирование метода hashCode():");
        System.out.println("   p1.hashCode() = " + p1.hashCode());
        System.out.println("   p3.hashCode() = " + p3.hashCode());
        System.out.println("   p5.hashCode() = " + p5.hashCode());
        System.out.println("   Проверка согласованности:");
        System.out.println("   p1.equals(p3) && p1.hashCode() == p3.hashCode(): " +
                (p1.equals(p3) && p1.hashCode() == p3.hashCode()));

        System.out.println("\n1.4 Тестирование метода clone():");
        FunctionPoint p6 = (FunctionPoint) p1.clone();
        System.out.println("   p1 = " + p1);
        System.out.println("   p6 (клон) = " + p6);
        System.out.println("   p1.equals(p6): " + p1.equals(p6));
        System.out.println("   p1 == p6: " + (p1 == p6) + " (должно быть false - разные объекты)");

        // Изменяем оригинал
        p1.setX(10.0);
        System.out.println("   После изменения p1.x = 10.0:");
        System.out.println("   p1 = " + p1);
        System.out.println("   p6 = " + p6);
        System.out.println("   p1.equals(p6): " + p1.equals(p6) + " (должно быть false)");
    }

    private static void testArrayTabulatedFunction() throws InappropriateFunctionPointException {
        System.out.println("\n2.1 Создание тестовых функций:");
        FunctionPoint[] points1 = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        FunctionPoint[] points2 = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        FunctionPoint[] points3 = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1.001), // небольшое отличие
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        ArrayTabulatedFunction func1 = new ArrayTabulatedFunction(points1);
        ArrayTabulatedFunction func2 = new ArrayTabulatedFunction(points2);
        ArrayTabulatedFunction func3 = new ArrayTabulatedFunction(points3);

        System.out.println("   func1 создана с " + func1.getPointsCount() + " точками");
        System.out.println("   func2 создана с " + func2.getPointsCount() + " точками");
        System.out.println("   func3 создана с " + func3.getPointsCount() + " точками");

        System.out.println("\n2.2 Тестирование метода toString():");
        System.out.println("   func1.toString() = " + func1.toString());
        System.out.println("   Ожидаемый формат: {(x1; y1), (x2; y2), ...}");

        System.out.println("\n2.3 Тестирование метода equals():");
        System.out.println("   func1.equals(func2): " + func1.equals(func2) + " (должно быть true)");
        System.out.println("   func1.equals(func3): " + func1.equals(func3) + " (должно быть false)");
        System.out.println("   func1.equals(null): " + func1.equals(null) + " (должно быть false)");
        System.out.println("   func1.equals(\"строка\"): " + func1.equals("строка") + " (должно быть false)");

        // Тестирование с разным количеством точек
        FunctionPoint[] points4 = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4)
        };
        ArrayTabulatedFunction func4 = new ArrayTabulatedFunction(points4);
        System.out.println("   func1.equals(func4): " + func1.equals(func4) + " (должно быть false, разное кол-во точек)");

        System.out.println("\n2.4 Тестирование метода hashCode():");
        System.out.println("   func1.hashCode() = " + func1.hashCode());
        System.out.println("   func2.hashCode() = " + func2.hashCode());
        System.out.println("   func3.hashCode() = " + func3.hashCode());
        System.out.println("   func4.hashCode() = " + func4.hashCode());

        System.out.println("   Проверка согласованности:");
        System.out.println("   func1.equals(func2) && func1.hashCode() == func2.hashCode(): " +
                (func1.equals(func2) && func1.hashCode() == func2.hashCode()));
        System.out.println("   !func1.equals(func3) && func1.hashCode() != func3.hashCode(): " +
                (!func1.equals(func3) && func1.hashCode() != func3.hashCode()));

        System.out.println("\n2.5 Тестирование изменения хэш-кода при изменении функции:");
        System.out.println("   Исходный hashCode func1: " + func1.hashCode());
        func1.setPointY(1, 1.001); // Меняем одну точку
        System.out.println("   hashCode после изменения func1[1].y: " + func1.hashCode());
        System.out.println("   func1.equals(func3) после изменения: " + func1.equals(func3) + " (должно быть true)");
    }

    private static void testLinkedListTabulatedFunction() throws InappropriateFunctionPointException {
        System.out.println("\n3.1 Создание тестовых функций (связный список):");
        FunctionPoint[] points1 = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        FunctionPoint[] points2 = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        LinkedListTabulatedFunction func1 = new LinkedListTabulatedFunction(points1);
        LinkedListTabulatedFunction func2 = new LinkedListTabulatedFunction(points2);

        System.out.println("   func1 (LinkedList) создана с " + func1.getPointsCount() + " точками");
        System.out.println("   func2 (LinkedList) создана с " + func2.getPointsCount() + " точками");

        System.out.println("\n3.2 Тестирование метода toString():");
        System.out.println("   func1.toString() = " + func1.toString());
        System.out.println("   Ожидаемый формат: {(x1; y1), (x2; y2), ...}");

        System.out.println("\n3.3 Тестирование метода equals():");
        System.out.println("   func1.equals(func2): " + func1.equals(func2) + " (должно быть true)");

        // Добавляем точку и проверяем
        func2.addPoint(new FunctionPoint(4, 16));
        System.out.println("   После добавления точки в func2:");
        System.out.println("   func1.equals(func2): " + func1.equals(func2) + " (должно быть false)");

        System.out.println("\n3.4 Тестирование метода hashCode():");
        System.out.println("   func1.hashCode() = " + func1.hashCode());
        LinkedListTabulatedFunction func3 = new LinkedListTabulatedFunction(points1);
        System.out.println("   func3.hashCode() (новая функция с теми же точками) = " + func3.hashCode());
        System.out.println("   Проверка согласованности:");
        System.out.println("   func1.equals(func3) && func1.hashCode() == func3.hashCode(): " +
                (func1.equals(func3) && func1.hashCode() == func3.hashCode()));
    }

    private static void testCrossComparison() throws InappropriateFunctionPointException {
        System.out.println("\n4.1 Создание одинаковых функций разных типов:");
        FunctionPoint[] points = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4),
                new FunctionPoint(3, 9)
        };

        ArrayTabulatedFunction arrayFunc = new ArrayTabulatedFunction(points);
        LinkedListTabulatedFunction linkedFunc = new LinkedListTabulatedFunction(points);

        System.out.println("   ArrayTabulatedFunction создана");
        System.out.println("   LinkedListTabulatedFunction создана");

        System.out.println("\n4.2 Сравнение разных типов функций:");
        System.out.println("   arrayFunc.equals(linkedFunc): " + arrayFunc.equals(linkedFunc));
        System.out.println("   linkedFunc.equals(arrayFunc): " + linkedFunc.equals(arrayFunc));

        System.out.println("\n4.3 Хэш-коды разных типов с одинаковыми данными:");
        System.out.println("   arrayFunc.hashCode() = " + arrayFunc.hashCode());
        System.out.println("   linkedFunc.hashCode() = " + linkedFunc.hashCode());
        System.out.println("   Хэш-коды " + (arrayFunc.hashCode() == linkedFunc.hashCode() ? "совпадают" : "разные") +
                " (могут быть разные из-за разных структур)");

        System.out.println("\n4.4 Изменение и повторное сравнение:");
        arrayFunc.setPointY(2, 4.001);
        System.out.println("   После изменения arrayFunc[2].y:");
        System.out.println("   arrayFunc.equals(linkedFunc): " + arrayFunc.equals(linkedFunc));
    }

    private static void testCloneDeepCopy() throws InappropriateFunctionPointException {
        System.out.println("\n5.1 Тестирование глубокого клонирования ArrayTabulatedFunction:");

        FunctionPoint[] points = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1),
                new FunctionPoint(2, 4)
        };

        ArrayTabulatedFunction originalArray = new ArrayTabulatedFunction(points);
        ArrayTabulatedFunction clonedArray = (ArrayTabulatedFunction) originalArray.clone();

        System.out.println("   Оригинальная array функция создана");
        System.out.println("   Клонированная array функция создана");

        System.out.println("\n   Сравнение до изменений:");
        System.out.println("   originalArray.equals(clonedArray): " + originalArray.equals(clonedArray));
        System.out.println("   originalArray == clonedArray: " + (originalArray == clonedArray) + " (должно быть false)");

        // Проверяем, что точки тоже клонированы (глубокое клонирование)
        FunctionPoint origPoint = originalArray.getPoint(1);
        FunctionPoint clonedPoint = clonedArray.getPoint(1);
        System.out.println("   originalArray[1] == clonedArray[1]: " + (origPoint == clonedPoint) + " (должно быть false)");
        System.out.println("   originalArray[1].equals(clonedArray[1]): " + origPoint.equals(clonedPoint) + " (должно быть true)");

        System.out.println("\n   Изменяем оригинальную функцию:");
        originalArray.setPointY(0, 999);
        originalArray.setPointY(1, 888);
        originalArray.setPointY(2, 777);

        System.out.println("   После изменений оригинальной функции:");
        System.out.println("   originalArray[0].y = " + originalArray.getPointY(0));
        System.out.println("   clonedArray[0].y = " + clonedArray.getPointY(0));
        System.out.println("   originalArray.equals(clonedArray): " + originalArray.equals(clonedArray) + " (должно быть false)");

        System.out.println("\n5.2 Тестирование глубокого клонирования LinkedListTabulatedFunction:");

        LinkedListTabulatedFunction originalLinked = new LinkedListTabulatedFunction(points);
        LinkedListTabulatedFunction clonedLinked = (LinkedListTabulatedFunction) originalLinked.clone();

        System.out.println("   Оригинальная linked функция создана");
        System.out.println("   Клонированная linked функция создана");

        System.out.println("\n   Сравнение до изменений:");
        System.out.println("   originalLinked.equals(clonedLinked): " + originalLinked.equals(clonedLinked));

        System.out.println("\n   Изменяем оригинальную linked функцию:");
        originalLinked.setPointY(0, 555);
        originalLinked.setPointY(1, 666);
        originalLinked.setPointY(2, 777);

        System.out.println("   После изменений оригинальной linked функции:");
        System.out.println("   originalLinked[0].y = " + originalLinked.getPointY(0));
        System.out.println("   clonedLinked[0].y = " + clonedLinked.getPointY(0));
        System.out.println("   originalLinked.equals(clonedLinked): " + originalLinked.equals(clonedLinked) + " (должно быть false)");

        System.out.println("\n5.3 Проверка независимости клонированных объектов:");
        System.out.println("   Добавляем точку только в клонированный linked массив:");
        clonedLinked.addPoint(new FunctionPoint(3, 9));
        System.out.println("   clonedLinked точек: " + clonedLinked.getPointsCount());
        System.out.println("   originalLinked точек: " + originalLinked.getPointsCount());
        System.out.println("   Разное количество точек подтверждает глубокое клонирование");
    }

    private static void testEdgeCases() throws InappropriateFunctionPointException {
        System.out.println("\n6.1 Тестирование особых случаев:");

        System.out.println("   а) Функция с двумя точками:");
        FunctionPoint[] twoPoints = {
                new FunctionPoint(0, 0),
                new FunctionPoint(1, 1)
        };
        ArrayTabulatedFunction func2 = new ArrayTabulatedFunction(twoPoints);
        System.out.println("   func2.toString() = " + func2.toString());

        System.out.println("\n   б) Функция с большим количеством точек:");
        FunctionPoint[] manyPoints = new FunctionPoint[10];
        for (int i = 0; i < 10; i++) {
            manyPoints[i] = new FunctionPoint(i, i * i);
        }
        ArrayTabulatedFunction funcMany = new ArrayTabulatedFunction(manyPoints);
        System.out.println("   funcMany имеет " + funcMany.getPointsCount() + " точек");
        System.out.println("   Краткий toString(): " + funcMany.toString().substring(0, 50) + "...");

        System.out.println("\n   в) Функция с отрицательными координатами:");
        FunctionPoint[] negPoints = {
                new FunctionPoint(-3, 9),
                new FunctionPoint(-1, 1),
                new FunctionPoint(0, 0),
                new FunctionPoint(2, 4)
        };
        ArrayTabulatedFunction funcNeg = new ArrayTabulatedFunction(negPoints);
        System.out.println("   funcNeg.toString() = " + funcNeg.toString());

        System.out.println("\n   г) Сравнение с самим собой:");
        System.out.println("   funcNeg.equals(funcNeg): " + funcNeg.equals(funcNeg) + " (должно быть true)");

        System.out.println("\n   д) Хэш-код одинаковых объектов из разных вызовов конструктора:");
        ArrayTabulatedFunction funcA = new ArrayTabulatedFunction(twoPoints);
        ArrayTabulatedFunction funcB = new ArrayTabulatedFunction(twoPoints);
        System.out.println("   funcA.hashCode() == funcB.hashCode(): " + (funcA.hashCode() == funcB.hashCode()));
    }


}