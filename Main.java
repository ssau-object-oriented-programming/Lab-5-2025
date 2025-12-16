
public class Main {
    public static void main(String[] args) {
        
        testAssignment1();
        testAssignment2();
        testAssignment3();
        testAssignment4();
        testAssignment5();
    }
    
    private static void testAssignment1() {
        System.out.println("=== ЗАДАНИЕ 1: МЕТОДЫ КЛАССА FunctionPoint ===");
        
        try {
            // Создаем тестовые точки
            functions.FunctionPoint point1 = new functions.FunctionPoint(1.0, 2.0);
            functions.FunctionPoint point2 = new functions.FunctionPoint(1.0, 2.0);
            functions.FunctionPoint point3 = new functions.FunctionPoint(1.0, 3.0);
            functions.FunctionPoint point4 = new functions.FunctionPoint(2.0, 2.0);
            
            System.out.println("1. Тестирование метода toString():");
            System.out.println("   point1: " + point1.toString());
            System.out.println("   point3: " + point3.toString());
            System.out.println("   point4: " + point4.toString());
            
            System.out.println("\n2. Тестирование метода equals():");
            System.out.println("   point1.equals(point2): " + point1.equals(point2) + " (ожидается true)");
            System.out.println("   point1.equals(point3): " + point1.equals(point3) + " (ожидается false)");
            System.out.println("   point1.equals(point4): " + point1.equals(point4) + " (ожидается false)");
            System.out.println("   point1.equals(null): " + point1.equals(null) + " (ожидается false)");
            System.out.println("   point1.equals(\"строка\"): " + point1.equals("строка") + " (ожидается false)");
            
            // Тестирование с машинным эпсилоном
            functions.FunctionPoint point5 = new functions.FunctionPoint(1.0 + 1e-11, 2.0 + 1e-11);
            System.out.println("   point1.equals(point5 с погрешностью 1e-11): " + point1.equals(point5) + " (ожидается true)");
            
            functions.FunctionPoint point6 = new functions.FunctionPoint(1.0 + 1e-9, 2.0 + 1e-9);
            System.out.println("   point1.equals(point6 с погрешностью 1e-9): " + point1.equals(point6) + " (ожидается false)");
            
            System.out.println("\n3. Тестирование метода hashCode():");
            System.out.println("   point1.hashCode(): " + point1.hashCode());
            System.out.println("   point2.hashCode(): " + point2.hashCode());
            System.out.println("   point3.hashCode(): " + point3.hashCode());
            System.out.println("   Согласованность hashCode и equals:");
            System.out.println("   point1.hashCode() == point2.hashCode(): " + (point1.hashCode() == point2.hashCode()) + 
                             " (ожидается " + point1.equals(point2) + ")");
            
            System.out.println("\n4. Тестирование метода clone():");
            functions.FunctionPoint clonedPoint = point1.clone();
            System.out.println("   point1: " + point1);
            System.out.println("   clonedPoint: " + clonedPoint);
            System.out.println("   point1.equals(clonedPoint): " + point1.equals(clonedPoint) + " (ожидается true)");
            System.out.println("   point1 == clonedPoint: " + (point1 == clonedPoint) + " (ожидается false - разные объекты)");
            
            // Изменяем клон и проверяем, что оригинал не изменился
            clonedPoint.setX(10.0);
            clonedPoint.setY(20.0);
            System.out.println("\n   После изменения клона:");
            System.out.println("   point1: " + point1 + " (не должен измениться)");
            System.out.println("   clonedPoint: " + clonedPoint + " (должен измениться)");
            System.out.println("   point1.equals(clonedPoint): " + point1.equals(clonedPoint) + " (ожидается false)");
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
    }
    
    private static void testAssignment2() {
        System.out.println("=== ЗАДАНИЕ 2: МЕТОДЫ КЛАССА ArrayTabulatedFunction ===");
        
        try {
            // Создаем тестовые функции
            functions.FunctionPoint[] points1 = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 1.0),
                new functions.FunctionPoint(2.0, 4.0)
            };
            
            functions.FunctionPoint[] points2 = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 1.0),
                new functions.FunctionPoint(2.0, 4.0)
            };
            
            functions.FunctionPoint[] points3 = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 2.0), // отличается Y
                new functions.FunctionPoint(2.0, 4.0)
            };
            
            functions.FunctionPoint[] points4 = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(2.0, 4.0)  // меньше точек
            };
            
            functions.ArrayTabulatedFunction func1 = new functions.ArrayTabulatedFunction(points1);
            functions.ArrayTabulatedFunction func2 = new functions.ArrayTabulatedFunction(points2);
            functions.ArrayTabulatedFunction func3 = new functions.ArrayTabulatedFunction(points3);
            functions.ArrayTabulatedFunction func4 = new functions.ArrayTabulatedFunction(points4);
            
            System.out.println("1. Тестирование метода toString():");
            System.out.println("   func1: " + func1.toString());
            System.out.println("   func3: " + func3.toString());
            System.out.println("   func4: " + func4.toString());
            
            System.out.println("\n2. Тестирование метода equals():");
            System.out.println("   func1.equals(func2): " + func1.equals(func2) + " (ожидается true)");
            System.out.println("   func1.equals(func3): " + func1.equals(func3) + " (ожидается false)");
            System.out.println("   func1.equals(func4): " + func1.equals(func4) + " (ожидается false)");
            System.out.println("   func1.equals(null): " + func1.equals(null) + " (ожидается false)");
            System.out.println("   func1.equals(\"строка\"): " + func1.equals("строка") + " (ожидается false)");
            
            System.out.println("\n3. Тестирование метода hashCode():");
            System.out.println("   func1.hashCode(): " + func1.hashCode());
            System.out.println("   func2.hashCode(): " + func2.hashCode());
            System.out.println("   func3.hashCode(): " + func3.hashCode());
            System.out.println("   func4.hashCode(): " + func4.hashCode());
            
            System.out.println("\n4. Проверка согласованности equals() и hashCode():");
            System.out.println("   func1.equals(func2): " + func1.equals(func2) + 
                             ", hashCode равны: " + (func1.hashCode() == func2.hashCode()));
            System.out.println("   func1.equals(func3): " + func1.equals(func3) + 
                             ", hashCode равны: " + (func1.hashCode() == func3.hashCode()));
            
            System.out.println("\n5. Тестирование метода clone():");
            functions.ArrayTabulatedFunction clonedFunc = func1.clone();
            System.out.println("   func1: " + func1);
            System.out.println("   clonedFunc: " + clonedFunc);
            System.out.println("   func1.equals(clonedFunc): " + func1.equals(clonedFunc) + " (ожидается true)");
            System.out.println("   func1 == clonedFunc: " + (func1 == clonedFunc) + " (ожидается false)");
            
            // Проверка глубокого клонирования
            System.out.println("\n6. Проверка глубокого клонирования:");
            // Модифицируем оригинальную функцию
            func1.setPointY(1, 999.0);
            System.out.println("   После изменения func1:");
            System.out.println("   func1: " + func1);
            System.out.println("   clonedFunc: " + clonedFunc);
            System.out.println("   func1.equals(clonedFunc): " + func1.equals(clonedFunc) + " (ожидается false)");
            
            // Проверяем, что точки в клоне не изменились
            System.out.println("   clonedFunc.getPointY(1): " + clonedFunc.getPointY(1) + " (ожидается 1.0)");
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
    }
    
    private static void testAssignment3() {
        System.out.println("=== ЗАДАНИЕ 3: МЕТОДЫ КЛАССА LinkedListTabulatedFunction ===");
        
        try {
            // Создаем тестовые функции
            functions.FunctionPoint[] points1 = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 1.0),
                new functions.FunctionPoint(2.0, 4.0)
            };
            
            functions.FunctionPoint[] points2 = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 1.0),
                new functions.FunctionPoint(2.0, 4.0)
            };
            
            functions.FunctionPoint[] points3 = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 2.0), // отличается Y
                new functions.FunctionPoint(2.0, 4.0)
            };
            
            functions.LinkedListTabulatedFunction func1 = new functions.LinkedListTabulatedFunction(points1);
            functions.LinkedListTabulatedFunction func2 = new functions.LinkedListTabulatedFunction(points2);
            functions.LinkedListTabulatedFunction func3 = new functions.LinkedListTabulatedFunction(points3);
            
            System.out.println("1. Тестирование метода toString():");
            System.out.println("   func1: " + func1.toString());
            System.out.println("   func3: " + func3.toString());
            
            System.out.println("\n2. Тестирование метода equals():");
            System.out.println("   func1.equals(func2): " + func1.equals(func2) + " (ожидается true)");
            System.out.println("   func1.equals(func3): " + func1.equals(func3) + " (ожидается false)");
            System.out.println("   func1.equals(null): " + func1.equals(null) + " (ожидается false)");
            
            System.out.println("\n3. Тестирование метода hashCode():");
            System.out.println("   func1.hashCode(): " + func1.hashCode());
            System.out.println("   func2.hashCode(): " + func2.hashCode());
            System.out.println("   func3.hashCode(): " + func3.hashCode());
            
            System.out.println("\n4. Проверка согласованности equals() и hashCode():");
            System.out.println("   func1.equals(func2): " + func1.equals(func2) + 
                             ", hashCode равны: " + (func1.hashCode() == func2.hashCode()));
            System.out.println("   func1.equals(func3): " + func1.equals(func3) + 
                             ", hashCode равны: " + (func1.hashCode() == func3.hashCode()));
            
            System.out.println("\n5. Тестирование метода clone():");
            functions.LinkedListTabulatedFunction clonedFunc = func1.clone();
            System.out.println("   func1: " + func1);
            System.out.println("   clonedFunc: " + clonedFunc);
            System.out.println("   func1.equals(clonedFunc): " + func1.equals(clonedFunc) + " (ожидается true)");
            System.out.println("   func1 == clonedFunc: " + (func1 == clonedFunc) + " (ожидается false)");
            
            // Проверка глубокого клонирования
            System.out.println("\n6. Проверка глубокого клонирования:");
            // Модифицируем оригинальную функцию
            func1.setPointY(1, 999.0);
            System.out.println("   После изменения func1:");
            System.out.println("   func1: " + func1);
            System.out.println("   clonedFunc: " + clonedFunc);
            System.out.println("   func1.equals(clonedFunc): " + func1.equals(clonedFunc) + " (ожидается false)");
            
            // Проверяем, что точки в клоне не изменились
            System.out.println("   clonedFunc.getPointY(1): " + clonedFunc.getPointY(1) + " (ожидается 1.0)");
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
    }
    
    private static void testAssignment4() {
        System.out.println("=== ЗАДАНИЕ 4: СРАВНЕНИЕ РАЗНЫХ РЕАЛИЗАЦИЙ TabulatedFunction ===");
        
        try {
            // Создаем одинаковые функции разными способами
            functions.FunctionPoint[] points = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 1.0),
                new functions.FunctionPoint(2.0, 4.0),
                new functions.FunctionPoint(3.0, 9.0)
            };
            
            functions.ArrayTabulatedFunction arrayFunc = new functions.ArrayTabulatedFunction(points);
            functions.LinkedListTabulatedFunction linkedFunc = new functions.LinkedListTabulatedFunction(points);
            
            System.out.println("1. Сравнение ArrayTabulatedFunction и LinkedListTabulatedFunction:");
            System.out.println("   arrayFunc: " + arrayFunc);
            System.out.println("   linkedFunc: " + linkedFunc);
            System.out.println("   arrayFunc.equals(linkedFunc): " + arrayFunc.equals(linkedFunc) + " (ожидается true)");
            System.out.println("   linkedFunc.equals(arrayFunc): " + linkedFunc.equals(arrayFunc) + " (ожидается true)");
            
            System.out.println("\n2. Проверка работы clone() через интерфейс:");
            functions.TabulatedFunction arrayClone = arrayFunc.clone();
            functions.TabulatedFunction linkedClone = linkedFunc.clone();
            
            System.out.println("   arrayFunc.equals(arrayClone): " + arrayFunc.equals(arrayClone) + " (ожидается true)");
            System.out.println("   linkedFunc.equals(linkedClone): " + linkedFunc.equals(linkedClone) + " (ожидается true)");
            
            System.out.println("\n3. Проверка, что клоны разных типов:");
            System.out.println("   Тип arrayClone: " + arrayClone.getClass().getSimpleName());
            System.out.println("   Тип linkedClone: " + linkedClone.getClass().getSimpleName());
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
    }
    
    private static void testAssignment5() {
        System.out.println("=== ЗАДАНИЕ 5: КОМПЛЕКСНОЕ ТЕСТИРОВАНИЕ ===");
        
        try {
            System.out.println("1. Создание тестовых функций:");
            
            // Функция 1: квадратичная функция
            functions.FunctionPoint[] quadraticPoints = new functions.FunctionPoint[5];
            for (int i = 0; i < 5; i++) {
                double x = i;
                quadraticPoints[i] = new functions.FunctionPoint(x, x * x);
            }
            
            functions.ArrayTabulatedFunction quadraticArray = new functions.ArrayTabulatedFunction(quadraticPoints);
            functions.LinkedListTabulatedFunction quadraticLinked = new functions.LinkedListTabulatedFunction(quadraticPoints);
            
            System.out.println("   Квадратичная функция (x²):");
            System.out.println("   Array: " + quadraticArray);
            System.out.println("   LinkedList: " + quadraticLinked);
            
            // Функция 2: линейная функция
            functions.FunctionPoint[] linearPoints = {
                new functions.FunctionPoint(0.0, 0.0),
                new functions.FunctionPoint(1.0, 2.0),
                new functions.FunctionPoint(2.0, 4.0),
                new functions.FunctionPoint(3.0, 6.0)
            };
            
            functions.ArrayTabulatedFunction linearArray = new functions.ArrayTabulatedFunction(linearPoints);
            functions.LinkedListTabulatedFunction linearLinked = new functions.LinkedListTabulatedFunction(linearPoints);
            
            System.out.println("\n   Линейная функция (2x):");
            System.out.println("   Array: " + linearArray);
            System.out.println("   LinkedList: " + linearLinked);
            
            System.out.println("\n2. Тестирование equals() с разными функциями:");
            System.out.println("   quadraticArray.equals(linearArray): " + quadraticArray.equals(linearArray) + " (ожидается false)");
            System.out.println("   quadraticLinked.equals(linearLinked): " + quadraticLinked.equals(linearLinked) + " (ожидается false)");
            System.out.println("   quadraticArray.equals(quadraticLinked): " + quadraticArray.equals(quadraticLinked) + " (ожидается true)");
            
            System.out.println("\n3. Тестирование hashCode() и его согласованности:");
            System.out.println("   quadraticArray.hashCode(): " + quadraticArray.hashCode());
            System.out.println("   quadraticLinked.hashCode(): " + quadraticLinked.hashCode());
            System.out.println("   linearArray.hashCode(): " + linearArray.hashCode());
            System.out.println("   linearLinked.hashCode(): " + linearLinked.hashCode());
            
            System.out.println("\n4. Изменение функции и проверка изменения hashCode:");
            int originalHash = quadraticArray.hashCode();
            System.out.println("   Исходный hashCode: " + originalHash);
            
            // Незначительно изменяем одну точку
            quadraticArray.setPointY(2, quadraticArray.getPointY(2) + 0.001);
            int modifiedHash = quadraticArray.hashCode();
            System.out.println("   После изменения Y[2] на +0.001: " + modifiedHash);
            System.out.println("   Хэш изменился: " + (originalHash != modifiedHash) + " (ожидается true)");
            
            System.out.println("\n5. Глубокое клонирование и независимость объектов:");
            functions.TabulatedFunction original = quadraticLinked;
            functions.TabulatedFunction clone = original.clone();
            
            System.out.println("   Оригинал до изменения: " + original);
            System.out.println("   Клон до изменения: " + clone);
            
            // Модифицируем оригинал
            original.setPointY(1, 999.0);
            original.setPointY(3, 888.0);
            
            System.out.println("\n   После изменения оригинала:");
            System.out.println("   Оригинал: " + original);
            System.out.println("   Клон: " + clone);
            System.out.println("   original.equals(clone): " + original.equals(clone) + " (ожидается false)");
            
            System.out.println("\n6. Проверка конкретных значений в клоне:");
            System.out.println("   Клон Y[1]: " + clone.getPointY(1) + " (ожидается 1.0)");
            System.out.println("   Клон Y[3]: " + clone.getPointY(3) + " (ожидается 9.0)");
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();
    }
}