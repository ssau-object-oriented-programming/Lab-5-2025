import functions.*;
import functions.basic.*;
import functions.meta.*;
import java.io.*;


public class Main {
    public static void main(String[] args) {

        double[] values = {1.0, 3.0, 2.0, 4.0, 5.0};

        //создаем объекты функций
        ArrayTabulatedFunction arrayFunc1 = new ArrayTabulatedFunction(0, 4, 5);
        ArrayTabulatedFunction arrayFunc2 = new ArrayTabulatedFunction(0, 4, values);
        ArrayTabulatedFunction arrayFunc3 = new ArrayTabulatedFunction(0, 4, values);

        LinkedListTabulatedFunction listFunc1 = new LinkedListTabulatedFunction(0, 4, 5);
        LinkedListTabulatedFunction listFunc2 = new LinkedListTabulatedFunction(0, 4, values);
        LinkedListTabulatedFunction listFunc3 = new LinkedListTabulatedFunction(0, 4, values);

        System.out.println("ArrayTabulatedFunction: " + arrayFunc3);
        System.out.println("LinkedListTabulatedFunction: " + listFunc3);
        System.out.println();

        System.out.println("---------------------Проверка equals---------------------");
        System.out.println("arrayFunc2.equals(arrayFunc3) (одинаковые Array): " + arrayFunc2.equals(arrayFunc3));
        System.out.println("listFunc2.equals(listFunc3) (одинаковые LinkedList): " + listFunc2.equals(listFunc3));
        System.out.println("arrayFunc3.equals(listFunc3) (разные классы, одинаковые данные): " + arrayFunc3.equals(listFunc3));
        System.out.println("arrayFunc1.equals(arrayFunc3) (разные данные Array): " + arrayFunc1.equals(arrayFunc3));
        System.out.println("listFunc1.equals(listFunc3) (разные данные LinkedList): " + listFunc1.equals(listFunc2));
        //тест с null и другим типом
        System.out.println("arrayFunc3.equals(null): " + arrayFunc1.equals(null));
        System.out.println("arrayFunc3.equals(\"строка\"): " + arrayFunc3.equals("строка"));

        System.out.println();

        System.out.println("--------------------Проверка hashCode--------------------");
        System.out.println("arrayFunc1.hashCode(): " + arrayFunc1.hashCode());
        System.out.println("arrayFunc2.hashCode(): " + arrayFunc2.hashCode());
        System.out.println("arrayFunc3.hashCode(): " + arrayFunc3.hashCode());
        System.out.println();
        System.out.println("listFunc1.hashCode(): " + listFunc1.hashCode());
        System.out.println("listFunc2.hashCode(): " + listFunc2.hashCode());
        System.out.println("listFunc3.hashCode(): " + listFunc3.hashCode());
        System.out.println();

        // Проверка согласованности equals() и hashCode()
        System.out.println("Проверка согласованности equals() и hashCode():");
        System.out.println("arrayFunc2.equals(arrayFunc3): " + arrayFunc2.equals(arrayFunc3));
        System.out.println("arrayFunc2.hashCode() == arrayFunc3.hashCode(): " + (arrayFunc2.hashCode() == arrayFunc3.hashCode()));
        System.out.println();

        // Изменяем объект и смотрим на изменение хэш-кода
        System.out.println("Изменение объекта и хэш-кода:");
        System.out.println("arrayFunc2.hashCode() до изменения: " + arrayFunc2.hashCode());
        arrayFunc2.setPointY(2, 2.001); // Незначительное изменение

        System.out.println("arrayFunc2.hashCode() после изменения: " + arrayFunc2.hashCode());
        System.out.println("arrayFunc2.equals(arrayFunc3) после изменения: " + arrayFunc2.equals(arrayFunc3));

        System.out.println();

        System.out.println("---------------------Проверка clone--------------------");
        ArrayTabulatedFunction arrayClone = (ArrayTabulatedFunction) arrayFunc2.clone();

        System.out.println("ArrayTabulatedFunction оригинал: " + arrayFunc2);
        System.out.println("ArrayTabulatedFunction клон: " + arrayClone);
        System.out.println("Оригинал и клон равны: " + arrayFunc2.equals(arrayClone));
        System.out.println("Это один и тот же объект: " + (arrayFunc2 == arrayClone));
        System.out.println();

        //проверяем глубокое клонирование для Array
        System.out.println("Проверка глубокого клонирования ArrayTabulatedFunction:");

        arrayFunc2.setPointY(0, 999.0); //меняем оригинал
        System.out.println("После изменения оригинала:");
        System.out.println("Оригинал: " + arrayFunc2);
        System.out.println("Клон: " + arrayClone);
        System.out.println("Клон не изменился: " + !arrayFunc2.equals(arrayClone));

        System.out.println();

        LinkedListTabulatedFunction listClone = (LinkedListTabulatedFunction) listFunc2.clone();

        System.out.println("LinkedListTabulatedFunction оригинал: " + listFunc2);
        System.out.println("LinkedListTabulatedFunction клон: " + listClone);
        System.out.println("Оригинал и клон равны: " + listFunc2.equals(listClone));
        System.out.println("Это один и тот же объект: " + (listFunc2 == listClone));
        System.out.println();

        //проверяем глубокое клонирование для LinkedList
        System.out.println("Проверка глубокого клонирования LinkedListTabulatedFunction:");
        listFunc2.setPointY(0, 888.0); //меняем оригинал
        System.out.println("После изменения оригинала:");
        System.out.println("Оригинал: " + listFunc2);
        System.out.println("Клон: " + listClone);
        System.out.println("Клон не изменился: " + !listFunc2.equals(listClone));

    }
}