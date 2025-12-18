import functions.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЛАБОРАТОРНАЯ РАБОТА №5: ПЕРЕОПРЕДЕЛЕНИЕ МЕТОДОВ OBJECT ===\n");
        
        testFunctionPoint();
        testArrayTabulatedFunction();
        testLinkedListTabulatedFunction();
        testCrossComparison();
        testComplexScenarios();
    }
    
    private static void testFunctionPoint() {
        System.out.println("=== ТЕСТ 1: FunctionPoint ===");
        
        FunctionPoint p1 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p2 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p3 = new FunctionPoint(1.0, 3.0);
        
        System.out.println("1. toString():");
        System.out.println("   p1: " + p1.toString());
        
        System.out.println("\n2. equals():");
        System.out.println("   p1.equals(p2): " + p1.equals(p2) + " (true)");
        System.out.println("   p1.equals(p3): " + p1.equals(p3) + " (false)");
        System.out.println("   p1.equals(null): " + p1.equals(null) + " (false)");
        
        System.out.println("\n3. hashCode():");
        System.out.println("   p1.hashCode(): " + p1.hashCode());
        System.out.println("   p2.hashCode(): " + p2.hashCode());
        System.out.println("   p1.hashCode() == p2.hashCode(): " + (p1.hashCode() == p2.hashCode()));
        
        System.out.println("\n4. clone():");
        FunctionPoint clone = p1.clone();
        System.out.println("   p1.equals(clone): " + p1.equals(clone) + " (true)");
        System.out.println("   p1 == clone: " + (p1 == clone) + " (false)");
        
        clone.setX(10.0);
        System.out.println("   После изменения клона: p1.equals(clone): " + p1.equals(clone) + " (false)");
        System.out.println();
    }
    
    private static void testArrayTabulatedFunction() {
        System.out.println("=== ТЕСТ 2: ArrayTabulatedFunction ===");
        
        FunctionPoint[] points1 = {
            new FunctionPoint(0.0, 0.0),
            new FunctionPoint(1.0, 1.0),
            new FunctionPoint(2.0, 4.0)
        };
        
        FunctionPoint[] points2 = {
            new FunctionPoint(0.0, 0.0),
            new FunctionPoint(1.0, 1.0),
            new FunctionPoint(2.0, 4.0)
        };
        
        ArrayTabulatedFunction f1 = new ArrayTabulatedFunction(points1);
        ArrayTabulatedFunction f2 = new ArrayTabulatedFunction(points2);
        
        System.out.println("1. toString():");
        System.out.println("   f1: " + f1.toString());
        
        System.out.println("\n2. equals():");
        System.out.println("   f1.equals(f2): " + f1.equals(f2) + " (true)");
        
        System.out.println("\n3. hashCode():");
        System.out.println("   f1.hashCode(): " + f1.hashCode());
        System.out.println("   f2.hashCode(): " + f2.hashCode());
        System.out.println("   equals и hashCode согласованы: " + 
            (f1.equals(f2) == (f1.hashCode() == f2.hashCode())));
        
        System.out.println("\n4. clone() и глубокое клонирование:");
        ArrayTabulatedFunction clone = f1.clone();
        System.out.println("   f1.equals(clone): " + f1.equals(clone) + " (true)");
        
        f1.setPointY(1, 999.0);
        System.out.println("   После изменения f1:");
        System.out.println("   f1.equals(clone): " + f1.equals(clone) + " (false)");
        System.out.println("   clone.getPointY(1): " + clone.getPointY(1) + " (ожидается 1.0)");
        System.out.println();
    }
    
    private static void testLinkedListTabulatedFunction() {
        System.out.println("=== ТЕСТ 3: LinkedListTabulatedFunction ===");
        
        FunctionPoint[] points = {
            new FunctionPoint(0.0, 0.0),
            new FunctionPoint(1.0, 1.0),
            new FunctionPoint(2.0, 4.0)
        };
        
        LinkedListTabulatedFunction f1 = new LinkedListTabulatedFunction(points);
        LinkedListTabulatedFunction f2 = new LinkedListTabulatedFunction(points);
        
        System.out.println("1. toString():");
        System.out.println("   f1: " + f1.toString());
        
        System.out.println("\n2. equals():");
        System.out.println("   f1.equals(f2): " + f1.equals(f2) + " (true)");
        
        System.out.println("\n3. hashCode():");
        System.out.println("   f1.hashCode(): " + f1.hashCode());
        System.out.println("   f2.hashCode(): " + f2.hashCode());
        System.out.println("   equals и hashCode согласованы: " + 
            (f1.equals(f2) == (f1.hashCode() == f2.hashCode())));
        
        System.out.println("\n4. clone() и глубокое клонирование:");
        LinkedListTabulatedFunction clone = f1.clone();
        System.out.println("   f1.equals(clone): " + f1.equals(clone) + " (true)");
        
        f1.setPointY(1, 999.0);
        System.out.println("   После изменения f1:");
        System.out.println("   f1.equals(clone): " + f1.equals(clone) + " (false)");
        System.out.println("   clone.getPointY(1): " + clone.getPointY(1) + " (ожидается 1.0)");
        System.out.println();
    }
    
    private static void testCrossComparison() {
        System.out.println("=== ТЕСТ 4: Сравнение разных реализаций ===");
        
        FunctionPoint[] points = {
            new FunctionPoint(0.0, 0.0),
            new FunctionPoint(1.0, 1.0),
            new FunctionPoint(2.0, 4.0)
        };
        
        ArrayTabulatedFunction arrayFunc = new ArrayTabulatedFunction(points);
        LinkedListTabulatedFunction linkedFunc = new LinkedListTabulatedFunction(points);
        
        System.out.println("arrayFunc.equals(linkedFunc): " + arrayFunc.equals(linkedFunc) + " (true)");
        System.out.println("linkedFunc.equals(arrayFunc): " + linkedFunc.equals(arrayFunc) + " (true)");
        
        System.out.println("\nКлонирование через интерфейс:");
        TabulatedFunction arrayClone = arrayFunc.clone();
        TabulatedFunction linkedClone = linkedFunc.clone();
        System.out.println("arrayFunc.equals(arrayClone): " + arrayFunc.equals(arrayClone) + " (true)");
        System.out.println("linkedFunc.equals(linkedClone): " + linkedFunc.equals(linkedClone) + " (true)");
        System.out.println();
    }
    
    private static void testComplexScenarios() {
        System.out.println("=== ТЕСТ 5: Комплексные сценарии ===");
        
        // Создаем функцию x²
        FunctionPoint[] quadraticPoints = new FunctionPoint[5];
        for (int i = 0; i < 5; i++) {
            quadraticPoints[i] = new FunctionPoint(i, i * i);
        }
        
        ArrayTabulatedFunction quadratic = new ArrayTabulatedFunction(quadraticPoints);
        
        System.out.println("1. Проверка hashCode() при изменении:");
        int originalHash = quadratic.hashCode();
        System.out.println("   Исходный hashCode: " + originalHash);
        
        quadratic.setPointY(2, quadratic.getPointY(2) + 0.001);
        int newHash = quadratic.hashCode();
        System.out.println("   После изменения Y[2]: " + newHash);
        System.out.println("   Хэш изменился: " + (originalHash != newHash) + " (true)");
        
        System.out.println("\n2. Глубокое клонирование:");
        TabulatedFunction original = new LinkedListTabulatedFunction(quadraticPoints);
        TabulatedFunction clone = original.clone();
        
        System.out.println("   original.equals(clone): " + original.equals(clone) + " (true)");
        
        original.setPointY(1, 999.0);
        System.out.println("   После изменения оригинала:");
        System.out.println("   original.equals(clone): " + original.equals(clone) + " (false)");
        System.out.println("   clone.getPointY(1): " + clone.getPointY(1) + " (ожидается 1.0)");
        System.out.println();
    }
}