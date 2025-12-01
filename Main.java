import functions.*;
import functions.basic.*;
import functions.meta.*;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Лабораторная работа #5 ===");
            
            testObjectMethods();
            
            // Тестирование аналитических функций
            testBasicFunctions();
            
            // Тестирование комбинированных функций
            testMetaFunctions();
            
            // Тестирование табулирования и ввода/вывода
            testTabulationAndIO();
            
            // Тестирование сериализации
            testSerialization();

            // Тестирование Externalizable
            testExternalizable();
            
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void testObjectMethods() {
        System.out.println("\n--- Тестирование переопределенных методов Object ---");
        
        // 1. Тестирование FunctionPoint
        System.out.println("\n1. Тестирование FunctionPoint:");
        FunctionPoint point1 = new FunctionPoint(1.5, 2.7);
        FunctionPoint point2 = new FunctionPoint(1.5, 2.7);
        FunctionPoint point3 = new FunctionPoint(1.5, 2.8);
        
        System.out.println("point1: " + point1.toString());
        System.out.println("point2: " + point2.toString());
        System.out.println("point1.equals(point2): " + point1.equals(point2));
        System.out.println("point1.equals(point3): " + point1.equals(point3));
        System.out.println("point1.hashCode(): " + point1.hashCode());
        System.out.println("point2.hashCode(): " + point2.hashCode());
        System.out.println("point3.hashCode(): " + point3.hashCode());
        
        // 2. Тестирование ArrayTabulatedFunction
        System.out.println("\n2. Тестирование ArrayTabulatedFunction:");
        FunctionPoint[] points1 = {
            new FunctionPoint(0, 1),
            new FunctionPoint(1, 2), 
            new FunctionPoint(2, 3)
        };
        FunctionPoint[] points2 = {
            new FunctionPoint(0, 1),
            new FunctionPoint(1, 2),
            new FunctionPoint(2, 3)
        };
        
        ArrayTabulatedFunction arrayFunc1 = new ArrayTabulatedFunction(points1);
        ArrayTabulatedFunction arrayFunc2 = new ArrayTabulatedFunction(points2);
        ArrayTabulatedFunction arrayFunc3 = (ArrayTabulatedFunction) arrayFunc1.clone();
        
        System.out.println("arrayFunc1: " + arrayFunc1.toString());
        System.out.println("arrayFunc1.equals(arrayFunc2): " + arrayFunc1.equals(arrayFunc2));
        System.out.println("arrayFunc1.hashCode(): " + arrayFunc1.hashCode());
        System.out.println("arrayFunc2.hashCode(): " + arrayFunc2.hashCode());
        
        // Проверка глубокого клонирования
        arrayFunc1.setPointY(0, 999); // Меняем исходную функцию
        System.out.println("После изменения arrayFunc1:");
        System.out.println("arrayFunc1: " + arrayFunc1.toString());
        System.out.println("arrayFunc3 (клон): " + arrayFunc3.toString());
        System.out.println("Глубокое клонирование работает: " + !arrayFunc1.equals(arrayFunc3));
        
        // 3. Тестирование LinkedListTabulatedFunction
        System.out.println("\n3. Тестирование LinkedListTabulatedFunction:");
        LinkedListTabulatedFunction listFunc1 = new LinkedListTabulatedFunction(points1);
        LinkedListTabulatedFunction listFunc2 = new LinkedListTabulatedFunction(points2);
        LinkedListTabulatedFunction listFunc3 = (LinkedListTabulatedFunction) listFunc1.clone();
        
        System.out.println("listFunc1: " + listFunc1.toString());
        System.out.println("listFunc1.equals(listFunc2): " + listFunc1.equals(listFunc2));
        System.out.println("listFunc1.equals(arrayFunc1): " + listFunc1.equals(arrayFunc1));
        
        // Проверка глубокого клонирования для списка
        listFunc1.setPointY(0, 888); // Меняем исходную функцию
        System.out.println("После изменения listFunc1:");
        System.out.println("listFunc1: " + listFunc1.toString());
        System.out.println("listFunc3 (клон): " + listFunc3.toString());
        System.out.println("Глубокое клонирование работает: " + !listFunc1.equals(listFunc3));
        
        // 4. Проверка согласованности equals() и hashCode()
        System.out.println("\n4. Проверка согласованности equals() и hashCode():");
        System.out.println("point1.equals(point2) && point1.hashCode() == point2.hashCode(): " + 
                          (point1.equals(point2) && point1.hashCode() == point2.hashCode()));
        
        // 5. Тестирование разных реализаций
        System.out.println("\n5. Сравнение Array и LinkedList реализаций:");

        // Создаем свежие объекты для корректного сравнения
        ArrayTabulatedFunction freshArrayForCompare = new ArrayTabulatedFunction(points1);
        LinkedListTabulatedFunction freshListForCompare = new LinkedListTabulatedFunction(points1);

        System.out.println("Свежий Array (до изменений): " + freshArrayForCompare);
        System.out.println("Свежий LinkedList (до изменений): " + freshListForCompare);
        System.out.println("arrayFunc1.equals(listFunc1) после изменений: " + arrayFunc1.equals(listFunc1));
        System.out.println("freshArray.equals(freshList) до изменений: " + freshArrayForCompare.equals(freshListForCompare));
        System.out.println("hashCode свежего Array: " + freshArrayForCompare.hashCode());
        System.out.println("hashCode свежего LinkedList: " + freshListForCompare.hashCode());

        // 6. Тестирование незначительных изменений 
        System.out.println("\n6. Тестирование незначительных изменений:");
        
        // Тест незначительного изменения координаты точки
        FunctionPoint originalPoint = new FunctionPoint(2.0, 3.0);
        FunctionPoint slightlyChanged = new FunctionPoint(2.0001, 3.0001); // Изменение на 0.0001
        
        System.out.println("Исходная точка: " + originalPoint);
        System.out.println("Точка с изменением 0.0001: " + slightlyChanged);
        System.out.println("equals() для незначительного изменения: " + originalPoint.equals(slightlyChanged));
        System.out.println("hashCode исходной: " + originalPoint.hashCode());
        System.out.println("hashCode измененной: " + slightlyChanged.hashCode());
        System.out.println("Хэш-коды отличаются: " + (originalPoint.hashCode() != slightlyChanged.hashCode()));
        
        // Тест незначительного изменения в табулированной функции
        ArrayTabulatedFunction originalArray = new ArrayTabulatedFunction(
            new FunctionPoint[]{new FunctionPoint(0, 1), new FunctionPoint(1, 2), new FunctionPoint(2, 3)}
        );
        ArrayTabulatedFunction changedArray = (ArrayTabulatedFunction) originalArray.clone();
        changedArray.setPointY(1, 2.0001); // Незначительное изменение
        
        System.out.println("\nТабулированные функции:");
        System.out.println("Исходная: " + originalArray);
        System.out.println("С изменением Y[1] на 0.0001: " + changedArray);
        System.out.println("equals(): " + originalArray.equals(changedArray));
        System.out.println("hashCode исходной: " + originalArray.hashCode());
        System.out.println("hashCode измененной: " + changedArray.hashCode());
        System.out.println("Хэш-коды отличаются: " + (originalArray.hashCode() != changedArray.hashCode()));
         System.out.println("\n*Примечание: Хэш-коды точек могут совпадать при малых изменениях");
        System.out.println("из-за особенностей преобразования double в int.*");

        FunctionPoint p1 = new FunctionPoint(0.5, 0.5);
        FunctionPoint p2 = new FunctionPoint(0.501, 0.501);
        System.out.println("\nГарантированное изменение хэш-кода:");
        System.out.println("Точка 1: " + p1 + ", hashCode: " + p1.hashCode());
        System.out.println("Точка 2: " + p2 + ", hashCode: " + p2.hashCode());
        System.out.println("Хэш-коды разные: " + (p1.hashCode() != p2.hashCode()));

        // Проверка согласованности equals и hashCode
        System.out.println("\nПроверка согласованности equals() и hashCode():");
        System.out.println("Если equals() == true, то hashCode() должны быть равны: " +
            (point1.equals(point2) == (point1.hashCode() == point2.hashCode())));
        System.out.println("Если equals() == false, то hashCode() могут быть разными (но не обязаны): " +
            (!point1.equals(point3) && point1.hashCode() != point3.hashCode()));
    }
    
    private static void testBasicFunctions() {
        System.out.println("\n--- Тестирование базовых функций ---");
        
        // Экспонента
        Function exp = new Exp();
        System.out.println("Exp: f(0) = " + exp.getFunctionValue(0));
        System.out.println("Exp: f(1) = " + exp.getFunctionValue(1));
        
        // Логарифм
        Function log = new Log(Math.E);
        System.out.println("Ln: f(1) = " + log.getFunctionValue(1));
        System.out.println("Ln: f(Math.E) = " + log.getFunctionValue(Math.E));
        
        // Тригонометрические функции
        Function sin = new Sin();
        Function cos = new Cos();
        System.out.println("Sin(0) = " + sin.getFunctionValue(0));
        System.out.println("Cos(0) = " + cos.getFunctionValue(0));
        System.out.println("Sin(pi/2) = " + sin.getFunctionValue(Math.PI/2));
    }
    
    private static void testMetaFunctions() {
        System.out.println("\n--- Тестирование комбинированных функций ---");
        
        Function sin = new Sin();
        Function cos = new Cos();
        
        // Сумма sin² + cos² (должна быть ≈ 1)
        Function sin2 = new Power(sin, 2);
        Function cos2 = new Power(cos, 2);
        Function sum = new Sum(sin2, cos2);
        
        System.out.println("sin²(x) + cos²(x) для различных x:");
        for (double x = 0; x <= Math.PI; x += Math.PI/4) {
            System.out.printf("  x=%.2f: %.6f%n", x, sum.getFunctionValue(x));
        }
        
        // Композиция
        Function exp = new Exp();
        Function ln = new Log(Math.E);
        Function composition = new Composition(exp, ln);
        System.out.println("exp(ln(5)) = " + composition.getFunctionValue(5));
    }
    
    private static void testTabulationAndIO() throws IOException {
        System.out.println("\n--- Тестирование табулирования и ввода/вывода ---");
        
        // Создаем функции
        Function sin = new Sin();
        Function cos = new Cos();
        
        // Пункт 1: Вывод Sin и Cos на отрезке от 0 до pi с шагом 0.1
        System.out.println("Sin(x) на отрезке [0, pi] с шагом 0.1:");
        for (double x = 0; x <= Math.PI; x += 0.1) {
            System.out.printf("  sin(%.1f) = %.6f%n", x, sin.getFunctionValue(x));
        }
        
        System.out.println("Cos(x) на отрезке [0, pi] с шагом 0.1:");
        for (double x = 0; x <= Math.PI; x += 0.1) {
            System.out.printf("  cos(%.1f) = %.6f%n", x, cos.getFunctionValue(x));
        }
        
        // Пункт 2: Табулированные аналоги с 10 точками
        TabulatedFunction tabulatedSin = TabulatedFunctions.tabulate(sin, 0, Math.PI, 10);
        TabulatedFunction tabulatedCos = TabulatedFunctions.tabulate(cos, 0, Math.PI, 10);
        
        System.out.println("Табулированный синус (0 до pi, 10 точек):");
        printTabulatedFunction(tabulatedSin);
        
        System.out.println("Табулированный косинус (0 до pi, 10 точек):");
        printTabulatedFunction(tabulatedCos);
        
        // Сравнение исходных и табулированных функций
        System.out.println("Сравнение исходного и табулированного синуса:");
        for (double x = 0; x <= Math.PI; x += 0.1) {
            double original = sin.getFunctionValue(x);
            double tabulated = tabulatedSin.getFunctionValue(x);
            System.out.printf("  x=%.1f: исходный=%.6f, табулированный=%.6f, разница=%.6f%n", 
                x, original, tabulated, Math.abs(original - tabulated));
        }
        
        // Пункт 3: Сумма квадратов табулированных функций
        Function sin2 = Functions.power(tabulatedSin, 2);
        Function cos2 = Functions.power(tabulatedCos, 2);
        Function sumSquares = Functions.sum(sin2, cos2);
        
        System.out.println("sin²(x) + cos²(x) через табулированные функции:");
        for (double x = 0; x <= Math.PI; x += 0.1) {
            System.out.printf("  x=%.2f: %.6f%n", x, sumSquares.getFunctionValue(x));
        }
        
        // Исследование влияния количества точек
        System.out.println("Исследование влияния количества точек на точность:");
        for (int points : new int[]{5, 10, 20, 50}) {
            TabulatedFunction testSin = TabulatedFunctions.tabulate(sin, 0, Math.PI, points);
            double error = Math.abs(testSin.getFunctionValue(Math.PI/2) - 1.0);
            System.out.printf("  %d точек: погрешность в pi/2 = %.8f%n", points, error);
        }
        
        // Тестирование записи в файл и чтения
        testFileIO();
    }
    
    private static void testFileIO() throws IOException {
        System.out.println("\n--- Тестирование ввода/вывода в файлы ---");
        
        // Пункт 4: Экспонента - символьные потоки
        Function exp = new Exp();
        TabulatedFunction tabulatedExp = TabulatedFunctions.tabulate(exp, 0, 10, 11);
        
        // Запись в символьный файл
        try (FileWriter fw = new FileWriter("exp_text.txt")) {
            TabulatedFunctions.writeTabulatedFunction(tabulatedExp, fw);
        }
        
        // Чтение из символьного файла
        TabulatedFunction readExp;
        try (FileReader fr = new FileReader("exp_text.txt")) {
            readExp = TabulatedFunctions.readTabulatedFunction(fr);
        }
        
        System.out.println("Сравнение исходной и прочитанной экспоненты (символьные потоки):");
        compareFunctions(tabulatedExp, readExp, 0, 10, 1);
        
        // Пункт 5: Логарифм - байтовые потоки
        Function ln = new Log(Math.E);
        TabulatedFunction tabulatedLn = TabulatedFunctions.tabulate(ln, 1, 10, 11);
        
        // Запись в байтовый файл
        try (FileOutputStream fos = new FileOutputStream("ln_binary.dat")) {
            TabulatedFunctions.outputTabulatedFunction(tabulatedLn, fos);
        }
        
        // Чтение из байтового файла
        TabulatedFunction readLn;
        try (FileInputStream fis = new FileInputStream("ln_binary.dat")) {
            readLn = TabulatedFunctions.inputTabulatedFunction(fis);
        }
        
        System.out.println("Сравнение исходного и прочитанного логарифма (байтовые потоки):");
        compareFunctions(tabulatedLn, readLn, 1, 10, 1);
        
        // Анализ файлов
        analyzeFiles();
    }
    
    private static void analyzeFiles() {
        System.out.println("\n--- Анализ файлов ---");
        File expText = new File("exp_text.txt");
        File lnBinary = new File("ln_binary.dat");
        File serializable = new File("serializable_ln_exp.dat");
        File externalizable = new File("externalizable_ln_exp.dat");
        
        System.out.println("Размеры файлов:");
        System.out.printf("  exp_text.txt (символьный): %d байт%n", expText.length());
        System.out.printf("  ln_binary.dat (байтовый): %d байт%n", lnBinary.length());
        System.out.printf("  serializable_ln_exp.dat (сериализация): %d байт%n", serializable.length());
        System.out.printf("  externalizable_ln_exp.dat (Externalizable): %d байт%n", externalizable.length());
        
        System.out.println("\nПреимущества/недостатки форматов:");
        System.out.println("  Символьный: читаем для человека, но больший размер");
        System.out.println("  Байтовый: компактный, но нечитаем для человека");
        System.out.println("  Сериализация: сохраняет всю структуру объекта, но зависит от версии Java");
        System.out.println("  Externalizable: более эффективный контроль над сериализацией");
    }
    
    private static void testSerialization() throws IOException, ClassNotFoundException {
        System.out.println("\n--- Тестирование Serializable ---");
        
        // Требование: ln(exp(x)) на отрезке от 0 до 10 с 11 точками
        Function exp = new Exp();
        Function ln = new Log(Math.E);
        Function composition = Functions.composition(ln, exp); // ln(exp(x))
        
        // Создаем табулированную функцию
        TabulatedFunction tabulatedFunc = TabulatedFunctions.tabulate(composition, 0, 10, 11);
        
        System.out.println("Исходная функция ln(exp(x)) = x:");
        for (double x = 0; x <= 10; x += 1) {
            System.out.printf("  f(%.1f) = %.4f%n", x, tabulatedFunc.getFunctionValue(x));
        }
        
        // Сериализация Serializable
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("serializable_ln_exp.dat"))) {
            oos.writeObject(tabulatedFunc);
            System.out.println("Функция сериализована в serializable_ln_exp.dat");
        }
        
        // Десериализация
        TabulatedFunction deserializedFunc;
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("serializable_ln_exp.dat"))) {
            deserializedFunc = (TabulatedFunction) ois.readObject();
            System.out.println("Функция десериализована из serializable_ln_exp.dat");
        }
        
        // Сравнение
        System.out.println("Сравнение исходной и десериализованной функции:");
        for (double x = 0; x <= 10; x += 1) {
            double y1 = tabulatedFunc.getFunctionValue(x);
            double y2 = deserializedFunc.getFunctionValue(x);
            System.out.printf("  x=%.1f: исходная=%.4f, десериализованная=%.4f%n", x, y1, y2);
        }
        
        // Показываем размер файла
        File file = new File("serializable_ln_exp.dat");
        System.out.println("Размер Serializable файла: " + file.length() + " байт");
    }
    
    private static void testExternalizable() throws IOException, ClassNotFoundException {
        System.out.println("\n--- Тестирование Externalizable ---");
        
        // Требование: ln(exp(x)) на отрезке от 0 до 10 с 11 точками
        Function exp = new Exp();
        Function ln = new Log(Math.E);
        Function composition = Functions.composition(ln, exp); // ln(exp(x))
        
        // Создаем табулированную функцию с использованием ArrayTabulatedFunction
        TabulatedFunction tempFunc = TabulatedFunctions.tabulate(composition, 0, 10, 11);
        
        // Конвертируем в ArrayTabulatedFunction для Externalizable
        FunctionPoint[] points = new FunctionPoint[tempFunc.getPointsCount()];
        for (int i = 0; i < tempFunc.getPointsCount(); i++) {
            points[i] = tempFunc.getPoint(i);
        }
        ArrayTabulatedFunction func = new ArrayTabulatedFunction(points);
        
        System.out.println("Исходная функция ln(exp(x)) = x (Externalizable):");
        for (double x = 0; x <= 10; x += 1) {
            System.out.printf("  f(%.1f) = %.4f%n", x, func.getFunctionValue(x));
        }
        
        // Сериализация Externalizable
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("externalizable_ln_exp.dat"))) {
            oos.writeObject(func);
            System.out.println("Функция сериализована в externalizable_ln_exp.dat");
        }
        
        // Десериализация
        ArrayTabulatedFunction deserializedFunc;
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("externalizable_ln_exp.dat"))) {
            deserializedFunc = (ArrayTabulatedFunction) ois.readObject();
            System.out.println("Функция десериализована из externalizable_ln_exp.dat");
        }
        
        System.out.println("Сравнение исходной и десериализованной функции (Externalizable):");
        for (double x = 0; x <= 10; x += 1) {
            double y1 = func.getFunctionValue(x);
            double y2 = deserializedFunc.getFunctionValue(x);
            System.out.printf("  x=%.1f: исходная=%.4f, десериализованная=%.4f%n", x, y1, y2);
        }
        
        // Показываем размер файла
        File file = new File("externalizable_ln_exp.dat");
        System.out.println("Размер Externalizable файла: " + file.length() + " байт");
        
        // Сравнение размеров
        File serializableFile = new File("serializable_ln_exp.dat");
        System.out.println("Сравнение размеров файлов для ln(exp(x)):");
        System.out.println("  Serializable: " + serializableFile.length() + " байт");
        System.out.println("  Externalizable: " + file.length() + " байт");
        System.out.println("  Разница: " + (serializableFile.length() - file.length()) + " байт");
    }
    
    private static void printTabulatedFunction(TabulatedFunction function) {
        for (int i = 0; i < function.getPointsCount(); i++) {
            try {
                FunctionPoint point = function.getPoint(i);
                System.out.printf("  (%.2f, %.4f)%n", point.getX(), point.getY());
            } catch (Exception e) {
                System.out.println("  Ошибка при получении точки " + i);
            }
        }
    }
    
    private static void compareFunctions(TabulatedFunction f1, TabulatedFunction f2, 
                                       double from, double to, double step) {
        for (double x = from; x <= to; x += step) {
            double y1 = f1.getFunctionValue(x);
            double y2 = f2.getFunctionValue(x);
            System.out.printf("  x=%.1f: исходная=%.4f, прочитанная=%.4f%n", x, y1, y2);
        }
    }
}