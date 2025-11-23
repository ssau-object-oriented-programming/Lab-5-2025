import functions.*;

public class Main {
    public static void main(String[] args){
        testObjectMethods();
    }

    public static void testObjectMethods() {
        System.out.println("Тестирование переопределенных методов object");
        // Создаем тестовые наборы точек для различных сценариев тестирования
        FunctionPoint[] standardPoints = {
            new FunctionPoint(0.0, 2.0),   // Стандартный набор точек
            new FunctionPoint(1.0, 4.0),
            new FunctionPoint(2.0, 6.0)
        };
        
        FunctionPoint[] identicalPoints = {
            new FunctionPoint(0.0, 2.0),   // Идентичный набор для проверки equals
            new FunctionPoint(1.0, 4.0),
            new FunctionPoint(2.0, 6.0)
        };
        
        FunctionPoint[] differentCountPoints = {
            new FunctionPoint(0.0, 2.0),   // Меньше точек для проверки различий
            new FunctionPoint(2.0, 6.0)
        };
        
        FunctionPoint[] modifiedPoints = {
            new FunctionPoint(0.0, 2.0),
            new FunctionPoint(1.0, 4.5),   // Измененное значение Y для проверки чувствительности
            new FunctionPoint(2.0, 6.0)
        };

        // Создаем объекты функций для тестирования всех реализаций
        ArrayTabulatedFunction arrayStandard = new ArrayTabulatedFunction(standardPoints);
        ArrayTabulatedFunction arrayIdentical = new ArrayTabulatedFunction(identicalPoints);
        ArrayTabulatedFunction arrayDifferentCount = new ArrayTabulatedFunction(differentCountPoints);
        ArrayTabulatedFunction arrayModified = new ArrayTabulatedFunction(modifiedPoints);
        
        LinkedListTabulatedFunction linkedStandard = new LinkedListTabulatedFunction(standardPoints);
        LinkedListTabulatedFunction linkedIdentical = new LinkedListTabulatedFunction(identicalPoints);
        LinkedListTabulatedFunction linkedDifferentCount = new LinkedListTabulatedFunction(differentCountPoints);

        System.out.println("\n тестирование toString():");
        // Проверяем корректность строкового представления
        System.out.println("  ArrayTabulatedFunction: " + arrayStandard.toString());
        System.out.println("  LinkedListTabulatedFunction: " + linkedStandard.toString());

        System.out.println("\n тестирование equals():");
        // Тестируем различные сценарии сравнения
        System.out.println("  arrayStandard.equals(arrayIdentical): " + arrayStandard.equals(arrayIdentical) + " (должно быть true)");
        System.out.println("  arrayStandard.equals(arrayDifferentCount): " + arrayStandard.equals(arrayDifferentCount) + " (должно быть false)");
        System.out.println("  arrayStandard.equals(arrayModified): " + arrayStandard.equals(arrayModified) + " (должно быть false)");
        System.out.println("  linkedStandard.equals(linkedIdentical): " + linkedStandard.equals(linkedIdentical) + " (должно быть true)");
        System.out.println("  arrayStandard.equals(linkedStandard): " + arrayStandard.equals(linkedStandard) + " (должно быть true - кросс-реализация)");
        System.out.println("  arrayStandard.equals(\"текст\"): " + arrayStandard.equals("текст") + " (должно быть false - сравнение с другим типом)");
        System.out.println("  arrayStandard.equals(null): " + arrayStandard.equals(null) + " (должно быть false - сравнение с null)");

        System.out.println("\n тестирование hashCode():");
        // Проверяем вычисление хэш-кодов для различных объектов
        System.out.println("  arrayStandard.hashCode(): " + arrayStandard.hashCode());
        System.out.println("  arrayIdentical.hashCode(): " + arrayIdentical.hashCode() + " (должен совпадать с arrayStandard)");
        System.out.println("  arrayDifferentCount.hashCode(): " + arrayDifferentCount.hashCode() + " (должен отличаться)");
        System.out.println("  arrayModified.hashCode(): " + arrayModified.hashCode() + " (должен отличаться)");
        System.out.println("  linkedStandard.hashCode(): " + linkedStandard.hashCode() + " (должен совпадать с arrayStandard)");
        System.out.println("  linkedIdentical.hashCode(): " + linkedIdentical.hashCode() + " (должен совпадать с linkedStandard)");
        
        // Проверка согласованности методов equals() и hashCode()
        System.out.println("\n проверка согласованности equals() И hashCode():");
        boolean equalsConsistent = arrayStandard.equals(arrayIdentical) && 
                                 arrayStandard.hashCode() == arrayIdentical.hashCode();
        System.out.println("  cогласованность для одинаковых объектов: " + equalsConsistent + " (должно быть true)");
        
        boolean notEqualsConsistent = !arrayStandard.equals(arrayDifferentCount) || 
                                    arrayStandard.hashCode() != arrayDifferentCount.hashCode();
        System.out.println("  cогласованность для разных объектов: " + notEqualsConsistent + " (должно быть true)");

        System.out.println("\n тест чувствительности hashCode() к изменениям:");
        // Проверяем, что небольшие изменения влияют на хэш-код
        int initialHashCode = arrayStandard.hashCode();
        System.out.println("  начальный hashCode: " + initialHashCode);
        
        // Вносим небольшое изменение в данные
        arrayStandard.setPointY(1, 4.002); // Изменяем значение на несколько тысячных
        int changedHashCode = arrayStandard.hashCode();
        System.out.println("  после изменения Y[1] с 4.0 на 4.002: " + changedHashCode);
        System.out.println("  хэш-код изменился: " + (initialHashCode != changedHashCode) + " (должно быть true)");

        // Восстанавливаем исходное значение для дальнейших тестов
        arrayStandard.setPointY(1, 4.0);

        System.out.println("\n тестирование clone():");
        
        // Тестирование клонирования Array
        ArrayTabulatedFunction arrayClone = null;
        try {
            arrayClone = (ArrayTabulatedFunction) arrayStandard.clone();
            System.out.println("  arrayStandard.equals(arrayClone): " + arrayStandard.equals(arrayClone) + " (должно быть true)");
            System.out.println("  arrayStandard == arrayClone: " + (arrayStandard == arrayClone) + " (должно быть false - разные объекты)");
        } catch (CloneNotSupportedException e) {
            System.out.println("  ошибка клонирования ArrayTabulatedFunction: " + e.getMessage());
        }
        
        // Тестирование клонирования LinkedList
        LinkedListTabulatedFunction linkedClone = null;
        try {
            linkedClone = (LinkedListTabulatedFunction) linkedStandard.clone();
            System.out.println("  linkedStandard.equals(linkedClone): " + linkedStandard.equals(linkedClone) + " (должно быть true)");
            System.out.println("  linkedStandard == linkedClone: " + (linkedStandard == linkedClone) + " (должно быть false - разные объекты)");
        } catch (CloneNotSupportedException e) {
            System.out.println("  ошибка клонирования LinkedListTabulatedFunction: " + e.getMessage());
        }

        System.out.println("\n проверка глубокого клонирования:");
        // Проверяем, что клонирование действительно глубокое (deep copy)
        
        // Сохраняем исходные значения перед модификацией клонов
        double originalArrayValue = arrayStandard.getPointY(0);
        double originalLinkedValue = linkedStandard.getPointY(0);
        
        // Изменяем клонированные объекты - оригиналы не должны измениться
        if (arrayClone != null) {
            arrayClone.setPointY(0, 100.0);
        }
        if (linkedClone != null) {
            linkedClone.setPointY(0, 200.0);
        }
        
        System.out.println("  после модификации клонов:");
        System.out.println("  arrayStandard.getPointY(0): " + arrayStandard.getPointY(0) + " (оригинал без изменений - должно быть " + originalArrayValue + ")");
        if (arrayClone != null) {
            System.out.println("  arrayClone.getPointY(0): " + arrayClone.getPointY(0) + " (клон изменен - должно быть 100.0)");
        }
        System.out.println("  linkedStandard.getPointY(0): " + linkedStandard.getPointY(0) + " (оригинал без изменений - должно быть " + originalLinkedValue + ")");
        if (linkedClone != null) {
            System.out.println("  linkedClone.getPointY(0): " + linkedClone.getPointY(0) + " (клон изменен - должно быть 200.0)");
        }
        
        // Проверка глубокого копирования внутренних объектов (точек)
        if (arrayClone != null) {
            System.out.println("  arrayStandard.getPoint(0) == arrayClone.getPoint(0): " + 
                            (arrayStandard.getPoint(0) == arrayClone.getPoint(0)) + " (точки разные - должно быть false)");
        }
        if (linkedClone != null) {
            System.out.println("  linkedStandard.getPoint(0) == linkedClone.getPoint(0): " + 
                            (linkedStandard.getPoint(0) == linkedClone.getPoint(0)) + " (точки разные - должно быть false)");
        }

        System.out.println("\n тест работы с интерфейсом TabulatedFunction:");
        // Проверяем, что клонирование работает через интерфейс
        TabulatedFunction interfaceFunc = arrayStandard;
        try {
            TabulatedFunction interfaceClone = (TabulatedFunction) interfaceFunc.clone();
            System.out.println(" клонирование через интерфейс работает: " + interfaceFunc.equals(interfaceClone) + " (должно быть true)");
        } catch (CloneNotSupportedException e) {
            System.out.println(" ошибка клонирования через интерфейс: " + e.getMessage());
        }
        
        System.out.println("\nТестирование завершено");
    }
}