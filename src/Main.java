import functions.*;
import functions.basic.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("    ТЕСТИРОВАНИЕ    ");

        testFunctionPoint();
        testArrayTabulatedFunction();
        testLinkedListTabulatedFunction();
        testDop();
    }

    private static void testFunctionPoint() {
        System.out.println("Тест FunctionPoint");

        FunctionPoint pA = new FunctionPoint(2.5, -1.8);
        FunctionPoint pB = new FunctionPoint(2.5, -1.8);
        FunctionPoint pC = new FunctionPoint(2.5, 3.2);
        FunctionPoint pD = new FunctionPoint(4.7, -1.8);

        System.out.println("Созданы точки:");
        System.out.println("  A = " + pA);
        System.out.println("  B = " + pB);
        System.out.println("  C = " + pC);
        System.out.println("  D = " + pD);

        System.out.println("\nМетод toString():");
        System.out.println("  Формат точки A: " + pA);

        System.out.println("\nМетод equals():");
        System.out.println("  A.equals(B) = " + pA.equals(pB));
        System.out.println("  A.equals(C) = " + pA.equals(pC));
        System.out.println("  A.equals(D) = " + pA.equals(pD));
        System.out.println("  A.equals(null) = " + pA.equals(null));
        System.out.println("  A.equals(\"текст\") = " + pA.equals("текст"));

        System.out.println("\nМетод hashCode():");
        System.out.println("  hash(A) = " + pA.hashCode());
        System.out.println("  hash(B) = " + pB.hashCode());
        System.out.println("  hash(C) = " + pC.hashCode());
        System.out.println("  hash(D) = " + pD.hashCode());
        System.out.println("  hash(A) == hash(B)? " + (pA.hashCode() == pB.hashCode()));

        System.out.println("\nМетод clone() (глубокое клонирование):");
        FunctionPoint cloneA = (FunctionPoint) pA.clone();
        System.out.println("  Оригинал: " + pA);
        System.out.println("  Клон:     " + cloneA);
        System.out.println("  A == clone? " + (pA == cloneA));
        System.out.println("  A.equals(clone)? " + pA.equals(cloneA));

        cloneA.setX(10.0);
        System.out.println("\n  После изменения clone.x = 10.0:");
        System.out.println("  A.x = " + pA.getX());
        System.out.println("  clone.x = " + cloneA.getX());
        System.out.println("  A.equals(clone)? " + pA.equals(cloneA));
    }

    private static void testArrayTabulatedFunction() {
        System.out.println("\n\nТест ArrayTabulatedFunction");

        FunctionPoint[] parabola1 = {
                new FunctionPoint(-2.0, 4.0),
                new FunctionPoint(-1.0, 1.0),
                new FunctionPoint(0.0, 0.0),
                new FunctionPoint(1.0, 1.0),
                new FunctionPoint(2.0, 4.0)
        };

        FunctionPoint[] parabola2 = {
                new FunctionPoint(-2.0, 4.0),
                new FunctionPoint(-1.0, 1.0),
                new FunctionPoint(0.0, 0.0),
                new FunctionPoint(1.0, 1.0),
                new FunctionPoint(2.0, 4.0)
        };

        FunctionPoint[] parabola3 = {
                new FunctionPoint(0.0, 0.0),
                new FunctionPoint(1.0, 1.0),
                new FunctionPoint(2.0, 4.0)
        };

        ArrayTabulatedFunction func1 = new ArrayTabulatedFunction(parabola1);
        ArrayTabulatedFunction func2 = new ArrayTabulatedFunction(parabola2);
        ArrayTabulatedFunction func3 = new ArrayTabulatedFunction(parabola3);

        System.out.println("Созданы функции (парабола y=x²):");
        System.out.println("  Функция 1: " + func1);
        System.out.println("  Функция 2: " + func2 + " (такая же как 1)");
        System.out.println("  Функция 3: " + func3 + " (меньше точек)");

        System.out.println("\nМетод toString():");
        System.out.println("  Функция 1: " + func1);

        System.out.println("\nМетод equals():");
        System.out.println("  func1.equals(func2) = " + func1.equals(func2));
        System.out.println("  func1.equals(func3) = " + func1.equals(func3));
        System.out.println("  func1.equals(null) = " + func1.equals(null));
        System.out.println("  func1.equals(123) = " + func1.equals(123));

        System.out.println("\nМетод hashCode():");
        System.out.println("  hash(func1) = " + func1.hashCode());
        System.out.println("  hash(func2) = " + func2.hashCode());
        System.out.println("  hash(func3) = " + func3.hashCode());
        System.out.println("  hash(func1) == hash(func2)? " + (func1.hashCode() == func2.hashCode()));
        System.out.println("  hash(func1) == hash(func3)? " + (func1.hashCode() == func3.hashCode()));

        System.out.println("\nМетод clone() (глубокое клонирование):");
        ArrayTabulatedFunction func1Clone = (ArrayTabulatedFunction) func1.clone();
        System.out.println("  Оригинал: " + func1);
        System.out.println("  Клон:     " + func1Clone);
        System.out.println("  func1 == clone? " + (func1 == func1Clone));
        System.out.println("  func1.equals(clone)? " + func1.equals(func1Clone));

        func1Clone.setPointY(2, 100.0);
        System.out.println("\n  После изменения clone.points[2].y = 100.0:");
        System.out.println("  func1.points[2].y = " + func1.getPointY(2));
        System.out.println("  clone.points[2].y = " + func1Clone.getPointY(2));
        System.out.println("  func1.equals(clone)? " + func1.equals(func1Clone));
    }

    private static void testLinkedListTabulatedFunction() {
        System.out.println("\n\nТест LinkedListTabulatedFunction");

        FunctionPoint[] linearPoints = {
                new FunctionPoint(-1.0, -1.0),
                new FunctionPoint(0.0, 1.0),
                new FunctionPoint(1.0, 3.0),
                new FunctionPoint(2.0, 5.0)
        };

        LinkedListTabulatedFunction listFunc1 = new LinkedListTabulatedFunction(linearPoints);
        LinkedListTabulatedFunction listFunc2 = new LinkedListTabulatedFunction(linearPoints);
        ArrayTabulatedFunction arrayFunc = new ArrayTabulatedFunction(linearPoints);

        System.out.println("Созданы функции (y = 2x + 1):");
        System.out.println("  LinkedList Function 1: " + listFunc1);
        System.out.println("  LinkedList Function 2: " + listFunc2 + " (такая же как 1)");
        System.out.println("  Array Function:   " + arrayFunc + " (та же функция)");

        System.out.println("\nМетод equals() (сравнение разных реализаций):");
        System.out.println("  list1.equals(list2) = " + listFunc1.equals(listFunc2));
        System.out.println("  list1.equals(array) = " + listFunc1.equals(arrayFunc));
        System.out.println("  array.equals(list1) = " + arrayFunc.equals(listFunc1));

        System.out.println("\nМетод hashCode():");
        System.out.println("  hash(list1) = " + listFunc1.hashCode());
        System.out.println("  hash(list2) = " + listFunc2.hashCode());
        System.out.println("  hash(array) = " + arrayFunc.hashCode());
        System.out.println("  hash(list1) == hash(list2)? " + (listFunc1.hashCode() == listFunc2.hashCode()));

        System.out.println("\nМетод clone() (глубокое клонирование):");
        LinkedListTabulatedFunction listClone = (LinkedListTabulatedFunction) listFunc1.clone();
        System.out.println("  Оригинал: " + listFunc1);
        System.out.println("  Клон:     " + listClone);
        System.out.println("  list1 == clone? " + (listFunc1 == listClone));
        System.out.println("  list1.equals(clone)? " + listFunc1.equals(listClone));

        listFunc1.setPointY(1, 999.0);
        System.out.println("\n  После изменения оригинала list1.points[1].y = 999.0:");
        System.out.println("  list1.points[1].y = " + listFunc1.getPointY(1));
        System.out.println("  clone.points[1].y = " + listClone.getPointY(1));
        System.out.println("  list1.equals(clone)? " + listFunc1.equals(listClone));
    }

    private static void testDop() {
        System.out.println("\n\nДополнительные тесты");

        System.out.println("Тест 1: Незначительное изменение координаты");
        ArrayTabulatedFunction testFunc = new ArrayTabulatedFunction(
                new FunctionPoint[]{
                        new FunctionPoint(1.0, 2.0),
                        new FunctionPoint(3.0, 4.0)
                }
        );

        System.out.println("  Исходная функция: " + testFunc);
        int originalHash = testFunc.hashCode();
        System.out.println("  Исходный хэш: " + originalHash);

        testFunc.setPointY(0, testFunc.getPointY(0) + 0.003);
        System.out.println("  После изменения Y[0] на +0.003: " + testFunc);
        int changedHash = testFunc.hashCode();
        System.out.println("  Новый хэш: " + changedHash);
        System.out.println("  Хэш изменился? " + (originalHash != changedHash));

        System.out.println("\nТест 2: Функции с/без нулевой точки");
        ArrayTabulatedFunction withZero = new ArrayTabulatedFunction(
                new FunctionPoint[]{
                        new FunctionPoint(-1.0, 1.0),
                        new FunctionPoint(0.0, 0.0),
                        new FunctionPoint(1.0, 1.0)
                }
        );

        ArrayTabulatedFunction withoutZero = new ArrayTabulatedFunction(
                new FunctionPoint[]{
                        new FunctionPoint(-1.0, 1.0),
                        new FunctionPoint(1.0, 1.0)
                }
        );

        System.out.println("  С нулевой точкой:   " + withZero);
        System.out.println("  Без нулевой точки:  " + withoutZero);
        System.out.println("  hash(с нулём) = " + withZero.hashCode());
        System.out.println("  hash(без нуля) = " + withoutZero.hashCode());
        System.out.println("  Хэши разные? " + (withZero.hashCode() != withoutZero.hashCode()));

        System.out.println("\nТест 3: Проверка согласованности equals() и hashCode()");

        Sin sin = new Sin();

        TabulatedFunction tabSin1 = TabulatedFunctions.tabulate(sin, 0, Math.PI/2, 3);
        TabulatedFunction tabSin2 = TabulatedFunctions.tabulate(sin, 0, Math.PI/2, 3);

        System.out.println("  Табулированный sin1: " + tabSin1);
        System.out.println("  Табулированный sin2: " + tabSin2 + " (такая же как sin1)");

        System.out.println("\n  Проверка согласованности:");
        System.out.println("  Если equals true → hashCode равны\n");
        System.out.println("  sin1.equals(sin2) = " + tabSin1.equals(tabSin2));
        System.out.println("  sin1.hashCode() == sin2.hashCode() = " + (tabSin1.hashCode() == tabSin2.hashCode()));

    }
}