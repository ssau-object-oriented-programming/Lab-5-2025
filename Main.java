import functions.*;


public class Main {
    public static void main(String[] args) {
        println("=== Testing ===\n");
        testObjectMethods(); // тест лр5
    }
    
    // з5: тестирование методов Object (toString, equals, hashCode, clone)
    private static void testObjectMethods() {
        println("--- Test 0: Object Methods (toString, equals, hashCode, clone)");
        
        // Создание функций
        FunctionPoint p1 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p2 = new FunctionPoint(1.0, 2.0);
        FunctionPoint p3 = new FunctionPoint(1.0, 2.0001);
        
        double[] vals1 = {1, 2, 3};
        double[] vals2 = {1, 2, 3};
        double[] vals3 = {1, 2, 4};
        
        TabulatedFunction af1 = new ArrayTabulatedFunction(0, 2, vals1);
        TabulatedFunction af2 = new ArrayTabulatedFunction(0, 2, vals2);
        TabulatedFunction af3 = new ArrayTabulatedFunction(0, 2, vals3);
        
        TabulatedFunction lf1 = new LinkedListTabulatedFunction(0, 2, vals1);
        
        // toString()
        println("\n[toString Test]");
        println("Point 1: " + p1); // (1.0; 2.0)
        println("AF1: " + af1);    // {(0.0; 1.0), (1.0; 2.0), (2.0; 3.0)}
        println("LF1: " + lf1);    // {(0.0; 1.0), (1.0; 2.0), (2.0; 3.0)}

        // equals() и hashCode()
        println("\n[equals&hashCode Test]");
        
        // FunctionPoint
        println("P1 == P2 (identical): " + p1.equals(p2)); // true
        println("P1 == P3 (diff Y): " + p1.equals(p3)); // false
        println("P1 hash: " + p1.hashCode());
        println("P2 hash: " + p2.hashCode());
        println("P3 hash: " + p3.hashCode());
        
        // ArrayTabulatedFunction
        println("\nAF1 == AF2 (identical array): " + af1.equals(af2)); // true
        println("AF1 == AF3 (diff Y): " + af1.equals(af3)); // false
        println("AF1 hash: " + af1.hashCode());
        println("AF2 hash: " + af2.hashCode());
        println("AF3 hash: " + af3.hashCode()); // Должен отличаться
        
        // Сравнение разных реализаций (Array vs Linked)
        println("\nAF1 == LF1 (Array vs Linked): " + af1.equals(lf1)); // true
        println("LF1 hash: " + lf1.hashCode()); // Должен совпадать с AF1
        
        // Проверка изменения хэш-кода при малом изменении
        try {
            af3.setPointY(2, 3.00000000001); // Изменение на 1e-11 (очень маленькое)
            println("\nAF3 hash (y=3.00000000001): " + af3.hashCode());
            println("AF1 == AF3 (small diff check): " + af1.equals(af3)); // Должно быть true, т.к. используется EPSILON 1e-9
            af3.setPointY(2, 3.0000001); // Изменение на 1e-7
            println("AF3 hash (y=3.0000001): " + af3.hashCode()); // Должен сильно измениться
            println("AF1 == AF3 (large diff check): " + af1.equals(af3)); // false
        } catch (Exception e) {
            System.err.println("Error during hash code manipulation test: " + e.getMessage());
        }
        
        // --- clone() (Глубокое клонирование) ---
        println("\n[Clone Test]");
        
        TabulatedFunction af1_clone = (TabulatedFunction) af1.clone();
        TabulatedFunction lf1_clone = (TabulatedFunction) lf1.clone();
        
        println("AF1 == AF1_clone: " + af1.equals(af1_clone)); // true
        
        // Изменяем исходный объект AF1
        try {
            af1.setPointY(1, 99.0);
        } catch (Exception e) { /* ignored */ }
        
        println("AF1 (changed): " + af1); // {(0.0; 1.0), (1.0; 99.0), (2.0; 3.0000001)}
        println("AF1_clone (original): " + af1_clone); // {(0.0; 1.0), (1.0; 2.0), (2.0; 3.0)}
        
        // Проверяем, что клонированный объект не изменился
        println("AF1 == AF1_clone after modification: " + af1.equals(af1_clone)); // false
        println("LF1 == LF1_clone: " + lf1.equals(lf1_clone)); // true
        
        // Изменяем исходный список LF1
        try {
            lf1.setPointY(1, -50.0);
        } catch (Exception e) { /* ignored */ }
        
        println("LF1 (changed): " + lf1); // {(0.0; 1.0), (1.0; -50.0), (2.0; 3.0)}
        println("LF1_clone (original): " + lf1_clone); // {(0.0; 1.0), (1.0; 2.0), (2.0; 3.0)}

        println();
    }
    
    public static void println(Object obj) {
    System.out.println(obj);
    }
    
    public static void println() {
    System.out.println();
    }
}