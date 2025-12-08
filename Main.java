import functions.*;
import functions.basic.*;



public class Main {
    public static void main(String[] args) {
         FunctionPoint[] points1 = {
            new FunctionPoint(0.0, 0.0),
            new FunctionPoint(1.0, 1.0),
            new FunctionPoint(2.0, 4.0),
            new FunctionPoint(3.0, 9.0)
        };
        
        FunctionPoint[] points2 = {
            new FunctionPoint(0.0, 0.0),
            new FunctionPoint(1.0, 1.0),
            new FunctionPoint(2.0, 4.0),
            new FunctionPoint(3.0, 9.0)
        };
        
        FunctionPoint[] points3 = {
            new FunctionPoint(0.0, 0.0),
            new FunctionPoint(1.0, -2.0),  
            new FunctionPoint(2.0, 4.0),
            new FunctionPoint(3.0, 9.0)
        };

        ArrayTabulatedFunction array1 = new ArrayTabulatedFunction(points1);
        LinkedListTabulatedFunction list1 = new LinkedListTabulatedFunction(points1);
        ArrayTabulatedFunction array2 = new ArrayTabulatedFunction(points2);
        LinkedListTabulatedFunction list2 = new LinkedListTabulatedFunction(points2);
        ArrayTabulatedFunction array3 = new ArrayTabulatedFunction(points3);
        LinkedListTabulatedFunction list3 = new LinkedListTabulatedFunction(points3);

        System.out.println("___ testing toString()____");
               
        System.out.println("ArrayTabulatedFunction: " + array1);
        System.out.println("LinkedListTabulatedFunction: " + list1);

        System.out.println("\n___ testing equals()____");

        // Сравнение одинаковых объектов одного класса
        System.out.println("\nsimilar ArrayTabulatedFunction:");
        System.out.println("array1.equals(array2): " + array1.equals(array2));
        System.out.println("array2.equals(array1): " + array2.equals(array1));
        
        System.out.println("\nsimilar LinkedListTabulatedFunction:");
        System.out.println("list1.equals(list2): " + list1.equals(list2));
        System.out.println("list2.equals(list1): " + list2.equals(list1));
        
        // Сравнение разных объектов одного класса
        System.out.println("\ndifferent ArrayTabulatedFunction:");
        System.out.println("array1.equals(array3): " + array1.equals(array3));
        
        System.out.println("\ndifferent LinkedListTabulatedFunction:");
        System.out.println("list1.equals(list3): " + list1.equals(list3));
        
        // Сравнение объектов разных классов с одинаковыми точками
        System.out.println("\ncomparison ArrayTabulatedFunction and LinkedListTabulatedFunction:");
        System.out.println("array1.equals(list1): " + array1.equals(list1));
        System.out.println("list1.equals(array1): " + list1.equals(array1));
        
        // Проверка с null и другим типом объекта
        System.out.println("\ntesting null and different type:");
        System.out.println("array1.equals(null): " + array1.equals(null));
        System.out.println("array1.equals(new Log(2)): " + array1.equals(new Log(2)));
        
        System.out.println("\n___ testing hashCode()____");

        System.out.println("\nsimilar objects:");
        System.out.println("array1.hashCode(): " + array1.hashCode());
        System.out.println("array2.hashCode(): " + array2.hashCode());
        System.out.println("list1.hashCode(): " + list1.hashCode());
        System.out.println("list2.hashCode(): " + list2.hashCode());
        
        System.out.println("\ndifferent objects:");
        System.out.println("array3.hashCode(): " + array3.hashCode());
        System.out.println("list3.hashCode(): " + list3.hashCode());
        
        // Проверка согласованности equals() и hashCode()
        System.out.println("\n equals() and hashCode():");
        System.out.println("array1.equals(array2) && array1.hashCode() == array2.hashCode(): " + 
            (array1.equals(array2) && array1.hashCode() == array2.hashCode()));
        System.out.println("!array1.equals(array3) && array1.hashCode() != array3.hashCode(): " + 
            (!array1.equals(array3) && array1.hashCode() != array3.hashCode()));
        
        // Изменение объекта и проверка изменения хэш-кода
        System.out.println("\nchanged object:");
        ArrayTabulatedFunction arrayFuncModified = new ArrayTabulatedFunction(points1);
        int originalHash = arrayFuncModified.hashCode();
        System.out.println("Original hash code: " + originalHash);
        
        try {
            arrayFuncModified.setPointY(1, 1.001); // Изменяем Y второй точки
            int modifiedHash = arrayFuncModified.hashCode();
            System.out.println("Hash code after change: " + modifiedHash);
            
        } catch (Exception e) {
            System.out.println("Ошибка при изменении точки: " + e.getMessage());
        }

        System.out.println("\n___ testing clone()____");

         // Проверка глубокого клонирования для ArrayTabulatedFunction
        System.out.println("ArrayTabulatedFunction:");
        ArrayTabulatedFunction arrayOriginal = new ArrayTabulatedFunction(points1);
        ArrayTabulatedFunction arrayClone = (ArrayTabulatedFunction) arrayOriginal.clone();
        
        System.out.println("Original: " + arrayOriginal);
        System.out.println("Clone: " + arrayClone);
        System.out.println("Original.equals(Clone): " + arrayOriginal.equals(arrayClone));
        System.out.println("Original == Clone: " + (arrayOriginal == arrayClone));
        
        // Изменяем оригинал
        try {
            arrayOriginal.setPointY(0, 10.0);
            System.out.println("\nAfter changes:");
            System.out.println("Original: " + arrayOriginal);
            System.out.println("Clone: " + arrayClone);
            System.out.println("Original.equals(Clone): " + arrayOriginal.equals(arrayClone));
        } catch (Exception e) {
            System.out.println("Ошибка при изменении: " + e.getMessage());
        }
        
        // Проверка глубокого клонирования для LinkedListTabulatedFunction
        System.out.println("\nLinkedListTabulatedFunction:");
        LinkedListTabulatedFunction listOriginal = new LinkedListTabulatedFunction(points1);
        LinkedListTabulatedFunction listClone = (LinkedListTabulatedFunction) listOriginal.clone();
        
        System.out.println("Original: " + listOriginal);
        System.out.println("Clone: " + listClone);
        System.out.println("Original.equals(Clone): " + listOriginal.equals(listClone));
        System.out.println("Original == Clone: " + (listOriginal == listClone));
        
        // Изменяем Original
        try {
            listOriginal.setPointY(1, 20.0);
            System.out.println("\nAfter changes:");
            System.out.println("Original: " + listOriginal);
            System.out.println("Clone: " + listClone);
            System.out.println("Original.equals(Clone): " + listOriginal.equals(listClone));
        } catch (Exception e) {
            System.out.println("Ошибка при изменении: " + e.getMessage());
        }
        
        // Проверка клонирования через интерфейс
        System.out.println("\ninterface TabulatedFunction:");
        TabulatedFunction tabulatedFunc = new ArrayTabulatedFunction(points1);
        TabulatedFunction clonedTabulatedFunc = (TabulatedFunction) tabulatedFunc.clone();
        System.out.println("Original.equals(Clone): " + tabulatedFunc.equals(clonedTabulatedFunc));
        
        // Проверка клонирования FunctionPoint
        System.out.println("\nFunctionPoint:");
        FunctionPoint pointOriginal = new FunctionPoint(5.0, 25.0);
        FunctionPoint pointClone = (FunctionPoint) pointOriginal.clone();
        System.out.println("Original point: " + pointOriginal);
        System.out.println("Clone point: " + pointClone);
        System.out.println("Original.equals(Clone): " + pointOriginal.equals(pointClone));
        System.out.println("Original == Clone: " + (pointOriginal == pointClone));
    }
}
    