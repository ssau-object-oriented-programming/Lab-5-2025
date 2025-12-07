import functions.*;

public class Main {
    public static void main(String[] args) {

        // создаем данные для тестов
        FunctionPoint[] points1 = { new FunctionPoint(-2.0, 4.0), new FunctionPoint(0.0, 0.0), new FunctionPoint(3.0, 9.0)};
        FunctionPoint[] points2 = { new FunctionPoint(-2.0, 4.0), new FunctionPoint(0.0, 0.0), new FunctionPoint(3.0, 9.0)};
        FunctionPoint[] points3 = { new FunctionPoint(-2.0, 4.0), new FunctionPoint(0.0, 1.5), new FunctionPoint(3.0, 9.0) };
        FunctionPoint[] points4 = { new FunctionPoint(-1.0, 1.0), new FunctionPoint(1.0, 1.0), new FunctionPoint(2.0, 4.0) };


        System.out.println("\n\n1) Создание объектов:");

        System.out.println("   ArrayTabulatedFunction:");
        ArrayTabulatedFunction arrayFunc1 = new ArrayTabulatedFunction(points1);
        System.out.println("   arrayFunc1 создан (на основе points1)");

        ArrayTabulatedFunction arrayFunc2 = new ArrayTabulatedFunction(points2);
        System.out.println("   arrayFunc2 создан (на основе points2)");

        ArrayTabulatedFunction arrayFunc3 = new ArrayTabulatedFunction(points3);
        System.out.println("   arrayFunc3 создан (на основе points3)");

        System.out.println("\n LinkedListTabulatedFunction:");
        LinkedListTabulatedFunction listFunc1 = new LinkedListTabulatedFunction(points1);
        System.out.println("   listFunc1 создан (на основе points1)");

        LinkedListTabulatedFunction listFunc2 = new LinkedListTabulatedFunction(points2);
        System.out.println("   listFunc2 создан (на основе points2)");

        LinkedListTabulatedFunction listFunc3 = new LinkedListTabulatedFunction(points3);
        System.out.println("   listFunc3 создан (на основе points3)");

        ArrayTabulatedFunction arrayFunc4 = new ArrayTabulatedFunction(points4);
        LinkedListTabulatedFunction listFunc4 = new LinkedListTabulatedFunction(points4);

        System.out.println("\n\n2) Тестирование toString():");
        System.out.println("   ArrayTabulatedFunction:");
        System.out.println("   arrayFunc1: " + arrayFunc1.toString());
        System.out.println("   arrayFunc3: " + arrayFunc3.toString());
        System.out.println("   arrayFunc4: " + arrayFunc4.toString());

        System.out.println("\n LinkedListTabulatedFunction:");
        System.out.println("   listFunc1:  " + listFunc1.toString());
        System.out.println("   listFunc3:  " + listFunc3.toString());
        System.out.println("   listFunc4:  " + listFunc4.toString());

        System.out.println("\n\n3) Тестирование equals():");
        System.out.println("   сравнение одинаковых функций одного типа:");
        System.out.println("   arrayFunc1.equals(arrayFunc2): " + arrayFunc1.equals(arrayFunc2) + " (ожидается: true)");
        System.out.println("   listFunc1.equals(listFunc2):   " + listFunc1.equals(listFunc2) + " (ожидается: true)");

        System.out.println("\n сравнение разных функций одного типа:");
        System.out.println("   arrayFunc1.equals(arrayFunc3): " + arrayFunc1.equals(arrayFunc3) + " (ожидается: false)");
        System.out.println("   listFunc1.equals(listFunc3):   " + listFunc1.equals(listFunc3) + " (ожидается: false)");

        System.out.println("\n сравнение функций разных типов:");
        System.out.println("   arrayFunc1.equals(listFunc1):  " + arrayFunc1.equals(listFunc1) + " (ожидается: true)");
        System.out.println("   arrayFunc3.equals(listFunc3):  " + arrayFunc3.equals(listFunc3) + " (ожидается: true)");
        System.out.println("   arrayFunc1.equals(listFunc3):  " + arrayFunc1.equals(listFunc3) + " (ожидается: false)");

        System.out.println("\n особые случаи:");
        System.out.println("   arrayFunc1.equals(null):       " + arrayFunc1.equals(null) + " (ожидается: false)");
        System.out.println("   arrayFunc1.equals(\"строка\"):  " + arrayFunc1.equals("строка") + " (ожидается: false)");
        System.out.println("   arrayFunc1.equals(arrayFunc1): " + arrayFunc1.equals(arrayFunc1) + " (ожидается: true)");


        System.out.println("\n\n4) Проверка hashCode():");
        System.out.println("  получение хэш-кодов:");
        int hashArray1 = arrayFunc1.hashCode();
        int hashArray2 = arrayFunc2.hashCode();
        int hashArray3 = arrayFunc3.hashCode();
        int hashList1 = listFunc1.hashCode();
        int hashList2 = listFunc2.hashCode();
        int hashList3 = listFunc3.hashCode();

        System.out.println("   arrayFunc1: " + hashArray1);
        System.out.println("   arrayFunc2: " + hashArray2);
        System.out.println("   arrayFunc3: " + hashArray3);
        System.out.println("   listFunc1:  " + hashList1);
        System.out.println("   listFunc2:  " + hashList2);
        System.out.println("   listFunc3:  " + hashList3);


        System.out.println("\n\n5) Проверка согласованности equals() и hashCode():");
        System.out.println("   для одинаковых объектов:");
        System.out.println("   arrayFunc1.equals(arrayFunc2): " + arrayFunc1.equals(arrayFunc2));
        System.out.println("   hashArray1 == hashArray2:      " + (hashArray1 == hashArray2));

        System.out.println("\n для разных объектов:");
        System.out.println("   arrayFunc1.equals(arrayFunc3): " + arrayFunc1.equals(arrayFunc3));
        System.out.println("   hashArray1 == hashArray3:      " + (hashArray1 == hashArray3));

        System.out.println("\n для одинаковых объектов разных типов:");
        System.out.println("   arrayFunc1.equals(listFunc1):  " + arrayFunc1.equals(listFunc1));
        System.out.println("   hashArray1 == hashList1:       " + (hashArray1 == hashList1));


        System.out.println("\n\n6) Изменение hashCode() при модификациях:");
        System.out.println("   исходное состояние:");
        System.out.println("   arrayFunc1: " + arrayFunc1.toString());
        int originalHash = arrayFunc1.hashCode();
        System.out.println("   исходный hashCode: " + originalHash);

        System.out.println("\nнезначительное изменение (меняем Y в точке с индексом 1):");
        arrayFunc1.setPointY(1, 0.0001);
        System.out.println("   после изменения arrayFunc1: " + arrayFunc1.toString());
        int modifiedHash = arrayFunc1.hashCode();
        System.out.println("   новый hashCode: " + modifiedHash);
        System.out.println("   хэш-коды совпадают? " + (originalHash == modifiedHash));

        // возвращаем исходное состояние
        arrayFunc1.setPointY(1, 0.0);

        System.out.println("\n\n\n7) Проверка работы clone():");

        System.out.println("клонирование ArrayTabulatedFunction:");
        ArrayTabulatedFunction arrayClone = (ArrayTabulatedFunction) arrayFunc1.clone();
        System.out.println("   оригинал (до модификации): " + arrayFunc1.toString());
        System.out.println("   клон (после клонирования): " + arrayClone.toString());
        System.out.println("   equals после клонирования: " + arrayFunc1.equals(arrayClone));

        System.out.println("\nклонирование LinkedListTabulatedFunction:");
        LinkedListTabulatedFunction listClone = (LinkedListTabulatedFunction) listFunc1.clone();
        System.out.println("   оригинал (до модификации): " + listFunc1.toString());
        System.out.println("   клон (после клонирования): " + listClone.toString());
        System.out.println("   equals после клонирования: " + listFunc1.equals(listClone));


        System.out.println("\n\n\n8) Проверяем глубокое клонирование:");

        System.out.println("модификация оригинального ArrayTabulatedFunction:");
        System.out.println("   arrayFunc1 до модификации:   " + arrayFunc1.toString());
        System.out.println("   arrayClone до модификации:   " + arrayClone.toString());


        arrayFunc1.setPoint(0, new FunctionPoint(-2.0, 10.0));
        arrayFunc1.setPointY(2, 15.0);

        System.out.println("   arrayFunc1 после модификации: " + arrayFunc1.toString());
        System.out.println("   arrayClone после модификации: " + arrayClone.toString());

        FunctionPoint[] expectedPoints = {new FunctionPoint(-2.0, 4.0), new FunctionPoint(0.0, 0.0), new FunctionPoint(3.0, 9.0)};
        ArrayTabulatedFunction expectedArray = new ArrayTabulatedFunction(expectedPoints);
        System.out.println("   изменился ли клон: " + arrayClone.equals(expectedArray));

        System.out.println("\n модификация оригинального LinkedListTabulatedFunction:");
        System.out.println("   listFunc1 до модификации:    " + listFunc1.toString());
        System.out.println("   listClone до модификации:    " + listClone.toString());


        FunctionPoint[] expectedListPoints = { new FunctionPoint(-2.0, 4.0), new FunctionPoint(0.0, 0.0), new FunctionPoint(3.0, 9.0)};

        listFunc1.setPoint(1, new FunctionPoint(0.0, 5.0));
        listFunc1.setPointX(2, 4.0);

        System.out.println("   listFunc1 после модификации: " + listFunc1.toString());
        System.out.println("   listClone после модификации: " + listClone.toString());

        LinkedListTabulatedFunction expectedList = new LinkedListTabulatedFunction(expectedListPoints);
        System.out.println("   изменился ли клон: " + listClone.equals(expectedList));

    }
}