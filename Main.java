import functions.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тест ЛР №5 ===\n");

        System.out.println("1. Метод toString():");
        FunctionPoint point = new FunctionPoint(1.5, 2.5);
        System.out.println("FunctionPoint: " + point);
        FunctionPoint[] points = {
                new FunctionPoint(0, 1),
                new FunctionPoint(1, 3),
                new FunctionPoint(2, 5)
        };
        ArrayTabulatedFunction arrayFunc = new ArrayTabulatedFunction(points);
        LinkedListTabulatedFunction listFunc = new LinkedListTabulatedFunction(points);
        System.out.println("ArrayTabulatedFunction: " + arrayFunc);
        System.out.println("LinkedListTabulatedFunction: " + listFunc);
        System.out.println("\n2. Метод equals():");
        ArrayTabulatedFunction arrayFunc2 = new ArrayTabulatedFunction(points);
        System.out.println("arrayFunc.equals(arrayFunc2): " + arrayFunc.equals(arrayFunc2));
        System.out.println("arrayFunc.equals(listFunc): " + arrayFunc.equals(listFunc));
        System.out.println("\n3. Метод hashCode():");
        System.out.println("arrayFunc.hashCode(): " + arrayFunc.hashCode());
        System.out.println("arrayFunc2.hashCode(): " + arrayFunc2.hashCode());
        System.out.println("Согласованность: " +
                (arrayFunc.equals(arrayFunc2) == (arrayFunc.hashCode() == arrayFunc2.hashCode())));
        System.out.println("изменение hash при незначительном изменении точки:");
        FunctionPoint originalPoint = new FunctionPoint(1.23456789, 2.34567890);
        FunctionPoint slightlyChangedPoint = new FunctionPoint(1.23456789, 2.34567891); // Изменение на 0.00000001
        System.out.println("Оригинальная точка: " + originalPoint);
        System.out.println("Слегка измененная точка: " + slightlyChangedPoint);
        System.out.println("Изменение всего на: " + Math.abs(originalPoint.getY() - slightlyChangedPoint.getY()));
        System.out.println("\nХэш-коды:");
        System.out.println("Оригинал: " + originalPoint.hashCode());
        System.out.println("Измененная: " + slightlyChangedPoint.hashCode());
        System.out.println("Хэш-коды равны? " + (originalPoint.hashCode() == slightlyChangedPoint.hashCode()));
        System.out.println("\n\nДля табулированной функции:");
        FunctionPoint[] originalPoints = {
                new FunctionPoint(0.0, 0.0),
                new FunctionPoint(1.0, 1.0),
                new FunctionPoint(2.0, 4.0),
                new FunctionPoint(3.0, 9.0)
        };

        FunctionPoint[] changedPoints = {
                new FunctionPoint(0.0, 0.0),
                new FunctionPoint(1.0, 1.0),
                new FunctionPoint(2.0, 4.00000001),
                new FunctionPoint(3.0, 9.0)
        };
        ArrayTabulatedFunction originalFunc = new ArrayTabulatedFunction(originalPoints);
        ArrayTabulatedFunction changedFunc = new ArrayTabulatedFunction(changedPoints);
        System.out.println("Оригинальная функция: " + originalFunc);
        System.out.println("Измененная функция: " + changedFunc);
        System.out.println("Функции равны? " + originalFunc.equals(changedFunc));
        System.out.println("\nХэш-коды функций:");
        System.out.println("Оригинал: " + originalFunc.hashCode());
        System.out.println("Измененная: " + changedFunc.hashCode());
        System.out.println("Хэш-коды равны? " + (originalFunc.hashCode() == changedFunc.hashCode()));
        System.out.println("\nПроверка согласованности equals() и hashCode():");
        System.out.println("Если equals() = false, то hashCode() должны быть разными:");
        System.out.println("equals() = " + originalFunc.equals(changedFunc));
        System.out.println("hashCode() равны = " + (originalFunc.hashCode() == changedFunc.hashCode()));
        System.out.println("Согласованность: " +
                (originalFunc.equals(changedFunc) == (originalFunc.hashCode() == changedFunc.hashCode())));

        System.out.println("\n4. Метод clone():");
        ArrayTabulatedFunction arrayClone = (ArrayTabulatedFunction) arrayFunc.clone();
        LinkedListTabulatedFunction listClone = (LinkedListTabulatedFunction) listFunc.clone();
        System.out.println("Исходный arrayFunc: " + arrayFunc);
        System.out.println("Клон arrayFunc: " + arrayClone);
        System.out.println("Клонирование успешно: " + arrayFunc.equals(arrayClone));

        arrayFunc.setPointY(1, 100);
        System.out.println("После изменения исходной функции:");
        System.out.println("arrayFunc[1].y = " + arrayFunc.getPointY(1));
        System.out.println("arrayClone[1].y = " + arrayClone.getPointY(1));
        System.out.println("Клонирование глубокое: " + (arrayFunc.getPointY(1) != arrayClone.getPointY(1)));
    }
}