import functions.ArrayTabulatedFunction;
import functions.FunctionPoint;
import functions.LinkedListTabulatedFunction;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("=== Проверка FunctionPoint ===\n");
        
        // Создание точек
        FunctionPoint p1 = new FunctionPoint(1.5, 2.5);
        FunctionPoint p2 = new FunctionPoint(1.5, 2.5);
        FunctionPoint p3 = new FunctionPoint(3.0, 4.0);
        
        // 1. Проверка toString()
        System.out.println("1. toString():");
        System.out.println("   p1 = " + p1);
        System.out.println("   p3 = " + p3);
        
        // 2. Проверка equals()
        System.out.println("\n2. equals():");
        System.out.println("   p1.equals(p2) = " + p1.equals(p2) + " (одинаковые)");
        System.out.println("   p1.equals(p3) = " + p1.equals(p3) + " (разные)");
        System.out.println("   p1.equals(null) = " + p1.equals(null));
        
        // 3. Проверка hashCode()
        System.out.println("\n3. hashCode():");
        System.out.println("   p1.hashCode() = " + p1.hashCode());
        System.out.println("   p2.hashCode() = " + p2.hashCode());
        System.out.println("   hashCode совпадают при equals true: " + 
                          (p1.hashCode() == p2.hashCode()));
        
        // 4. Проверка clone()
        System.out.println("\n4. clone():");
        FunctionPoint original = new FunctionPoint(5.0, 6.0);
        FunctionPoint cloned = (FunctionPoint) original.clone();
        System.out.println("   original = " + original);
        System.out.println("   cloned = " + cloned);
        System.out.println("   original.equals(cloned) = " + original.equals(cloned));
        System.out.println("   Это один объект? " + (original == cloned));
        
        cloned.set_x(10.0);
        System.out.println("   После изменения cloned.x = 10.0:");
        System.out.println("   original.x = " + original.get_x());
        System.out.println("   cloned.x = " + cloned.get_x());
        

        System.out.println("=== ПРОВЕРКА ===\n");
        
        // Создаем одинаковые точки
        FunctionPoint[] points = {
            new FunctionPoint(0, 1),
            new FunctionPoint(1, 3),
            new FunctionPoint(2, 5)
        };
        
        // Создаем функции
        ArrayTabulatedFunction arrayFunc = new ArrayTabulatedFunction(points);
        LinkedListTabulatedFunction listFunc = new LinkedListTabulatedFunction(points);
        
        // 1. Проверка toString()
        System.out.println("1. toString():");
        System.out.println("   Array: " + arrayFunc);
        System.out.println("   List:  " + listFunc);
        
        // 2. Проверка equals()
        System.out.println("\n2. equals():");
        System.out.println("   array.equals(array) = " + arrayFunc.equals(arrayFunc));
        
        ArrayTabulatedFunction arrayFunc2 = new ArrayTabulatedFunction(points);
        System.out.println("   array1.equals(array2) = " + arrayFunc.equals(arrayFunc2));
        
        System.out.println("   array.equals(list) = " + arrayFunc.equals(listFunc));
        System.out.println("   list.equals(array) = " + listFunc.equals(arrayFunc));
        
        // 3. Проверка hashCode()
        System.out.println("\n3. hashCode():");
        System.out.println("   array.hashCode = " + arrayFunc.hashCode());
        System.out.println("   array2.hashCode = " + arrayFunc2.hashCode());
        System.out.println("   list.hashCode = " + listFunc.hashCode());
        System.out.println("   array.hash == array2.hash? " + 
            (arrayFunc.hashCode() == arrayFunc2.hashCode()));
        
        // 4. Проверка clone()
        System.out.println("\n4. clone():");
        
        // Клонируем array
        ArrayTabulatedFunction arrayClone = (ArrayTabulatedFunction) arrayFunc.clone();
        System.out.println("   array == clone? " + (arrayFunc == arrayClone));
        System.out.println("   array.equals(clone)? " + arrayFunc.equals(arrayClone));
        
        // Меняем оригинал
        arrayFunc.setPointY(0, 100);
        System.out.println("   После изменения оригинала:");
        System.out.println("   array[0].y = " + arrayFunc.getPointY(0));
        System.out.println("   clone[0].y = " + arrayClone.getPointY(0));
        System.out.println("   Клон не изменился? " + (arrayClone.getPointY(0) == 1));
        
        // Клонируем list
        LinkedListTabulatedFunction listClone = (LinkedListTabulatedFunction) listFunc.clone();
        System.out.println("\n   list == clone? " + (listFunc == listClone));
        System.out.println("   list.equals(clone)? " + listFunc.equals(listClone));
        
        // Меняем оригинал
        listFunc.setPointY(1, 200);
        System.out.println("   После изменения оригинала:");
        System.out.println("   list[1].y = " + listFunc.getPointY(1));
        System.out.println("   clone[1].y = " + listClone.getPointY(1));
        System.out.println("   Клон не изменился? " + (listClone.getPointY(1) == 3));
        
    }
}
