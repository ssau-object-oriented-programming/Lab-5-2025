import functions.TabulatedFunction;
import functions.ArrayTabulatedFunction;
import functions.LinkedListTabulatedFunction;
import functions.FunctionPoint;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование метода toString() ===\n");
        
        FunctionPoint[] points1 = {
            new FunctionPoint(0.0, 1.2),
            new FunctionPoint(1.0, 3.8),
            new FunctionPoint(2.0, 15.2)
        };
        
        ArrayTabulatedFunction arrFunc1 = new ArrayTabulatedFunction(points1);
        LinkedListTabulatedFunction listFunc1 = new LinkedListTabulatedFunction(points1);
        
        System.out.println("ArrayTabulatedFunction: " + arrFunc1.toString());
        System.out.println("LinkedListTabulatedFunction: " + listFunc1.toString());
        System.out.println();
        
        System.out.println("=== Тестирование метода equals() ===\n");
        
        ArrayTabulatedFunction arrFunc2 = new ArrayTabulatedFunction(points1);
        LinkedListTabulatedFunction listFunc2 = new LinkedListTabulatedFunction(points1);
        
        FunctionPoint[] points2 = {
            new FunctionPoint(0.0, 1.2),
            new FunctionPoint(1.0, 3.8),
            new FunctionPoint(2.0, 15.2)
        };
        ArrayTabulatedFunction arrFunc3 = new ArrayTabulatedFunction(points2);
        
        FunctionPoint[] points3 = {
            new FunctionPoint(0.0, 1.2),
            new FunctionPoint(1.0, 3.9),
            new FunctionPoint(2.0, 15.2)
        };
        ArrayTabulatedFunction arrFunc4 = new ArrayTabulatedFunction(points3);
        
        FunctionPoint[] points4 = {
            new FunctionPoint(0.0, 1.2),
            new FunctionPoint(1.0, 3.8)
        };
        ArrayTabulatedFunction arrFunc5 = new ArrayTabulatedFunction(points4);
        
        System.out.println("arrFunc1.equals(arrFunc2) (одинаковые ArrayTabulatedFunction): " + arrFunc1.equals(arrFunc2));
        System.out.println("arrFunc1.equals(arrFunc3) (одинаковые ArrayTabulatedFunction, разные объекты): " + arrFunc1.equals(arrFunc3));
        System.out.println("arrFunc1.equals(listFunc1) (одинаковые данные, разные классы): " + arrFunc1.equals(listFunc1));
        System.out.println("listFunc1.equals(arrFunc1) (одинаковые данные, разные классы): " + listFunc1.equals(arrFunc1));
        System.out.println("arrFunc1.equals(arrFunc4) (разные данные): " + arrFunc1.equals(arrFunc4));
        System.out.println("arrFunc1.equals(arrFunc5) (разное количество точек): " + arrFunc1.equals(arrFunc5));
        System.out.println("arrFunc1.equals(null): " + arrFunc1.equals(null));
        System.out.println("arrFunc1.equals(\"строка\"): " + arrFunc1.equals("строка"));
        System.out.println();
        
        System.out.println("=== Тестирование метода hashCode() ===\n");
        
        System.out.println("arrFunc1.hashCode(): " + arrFunc1.hashCode());
        System.out.println("arrFunc2.hashCode(): " + arrFunc2.hashCode());
        System.out.println("arrFunc3.hashCode(): " + arrFunc3.hashCode());
        System.out.println("listFunc1.hashCode(): " + listFunc1.hashCode());
        System.out.println("arrFunc4.hashCode(): " + arrFunc4.hashCode());
        System.out.println("arrFunc5.hashCode(): " + arrFunc5.hashCode());
        System.out.println();
        
        System.out.println("Проверка согласованности equals() и hashCode():");
        System.out.println("arrFunc1.equals(arrFunc2) && arrFunc1.hashCode() == arrFunc2.hashCode(): " + 
            (arrFunc1.equals(arrFunc2) && arrFunc1.hashCode() == arrFunc2.hashCode()));
        System.out.println("arrFunc1.equals(arrFunc3) && arrFunc1.hashCode() == arrFunc3.hashCode(): " + 
            (arrFunc1.equals(arrFunc3) && arrFunc1.hashCode() == arrFunc3.hashCode()));
        System.out.println();
        
        System.out.println("Изменение координаты точки на несколько тысячных:");
        double originalY = arrFunc1.getPointY(1);
        arrFunc1.setPointY(1, originalY + 0.001);
        System.out.println("arrFunc1.hashCode() после изменения: " + arrFunc1.hashCode());
        System.out.println("arrFunc2.hashCode() (без изменений): " + arrFunc2.hashCode());
        arrFunc1.setPointY(1, originalY);
        System.out.println();
        
        System.out.println("=== Тестирование метода clone() ===\n");
        
        ArrayTabulatedFunction arrFunc1Clone = (ArrayTabulatedFunction) arrFunc1.clone();
        LinkedListTabulatedFunction listFunc1Clone = (LinkedListTabulatedFunction) listFunc1.clone();
        
        System.out.println("Исходная ArrayTabulatedFunction: " + arrFunc1.toString());
        System.out.println("Клон ArrayTabulatedFunction: " + arrFunc1Clone.toString());
        System.out.println("arrFunc1.equals(arrFunc1Clone): " + arrFunc1.equals(arrFunc1Clone));
        System.out.println("arrFunc1 == arrFunc1Clone: " + (arrFunc1 == arrFunc1Clone));
        System.out.println();
        
        System.out.println("Исходная LinkedListTabulatedFunction: " + listFunc1.toString());
        System.out.println("Клон LinkedListTabulatedFunction: " + listFunc1Clone.toString());
        System.out.println("listFunc1.equals(listFunc1Clone): " + listFunc1.equals(listFunc1Clone));
        System.out.println("listFunc1 == listFunc1Clone: " + (listFunc1 == listFunc1Clone));
        System.out.println();
        
        System.out.println("Проверка глубокого клонирования:");
        System.out.println("Изменяем исходную ArrayTabulatedFunction...");
        arrFunc1.setPointY(0, 999.0);
        System.out.println("Исходная после изменения: " + arrFunc1.toString());
        System.out.println("Клон после изменения исходной: " + arrFunc1Clone.toString());
        System.out.println("Клон не изменился: " + (arrFunc1.getPointY(0) != arrFunc1Clone.getPointY(0)));
        System.out.println();
        
        System.out.println("Изменяем исходную LinkedListTabulatedFunction...");
        listFunc1.setPointY(0, 888.0);
        System.out.println("Исходная после изменения: " + listFunc1.toString());
        System.out.println("Клон после изменения исходной: " + listFunc1Clone.toString());
        System.out.println("Клон не изменился: " + (listFunc1.getPointY(0) != listFunc1Clone.getPointY(0)));
        System.out.println();
        
        System.out.println("=== Тестирование FunctionPoint ===\n");
        
        FunctionPoint point1 = new FunctionPoint(1.1, -7.5);
        FunctionPoint point2 = new FunctionPoint(1.1, -7.5);
        FunctionPoint point3 = new FunctionPoint(1.1, -7.6);
        
        System.out.println("point1.toString(): " + point1.toString());
        System.out.println("point1.equals(point2): " + point1.equals(point2));
        System.out.println("point1.equals(point3): " + point1.equals(point3));
        System.out.println("point1.hashCode(): " + point1.hashCode());
        System.out.println("point2.hashCode(): " + point2.hashCode());
        System.out.println("point3.hashCode(): " + point3.hashCode());
        
        FunctionPoint point1Clone = (FunctionPoint) point1.clone();
        System.out.println("point1.clone().toString(): " + point1Clone.toString());
        System.out.println("point1.equals(point1Clone): " + point1.equals(point1Clone));
        System.out.println("point1 == point1Clone: " + (point1 == point1Clone));
        
        point1.setX(5.0);
        System.out.println("После изменения point1: point1=" + point1.toString() + ", point1Clone=" + point1Clone.toString());
    }
}
