package functions;

public class TabulatedFunctions {
    private static final double EPSILON = 1e-9;

    /*
     * В пакете `functions` создайте класс `TabulatedFunctions`, содержащий
     * вспомогательные статические методы для работы с табулированными функциями.
     * Сделайте так, чтобы в программе вне этого класса нельзя было создать его
     * объект.
     * 
     * Опишите в классе метод `public static TabulatedFunction tabulate(Function
     * function, double leftX, double rightX, int pointsCount)`, получающий функцию
     * и возвращающий её табулированный аналог на заданном отрезке с заданным
     * количеством точек.
     * 
     * Если указанные границы для табулирования выходят за область определения
     * функции, метод должен выбрасывать исключение `IllegalArgumentException`.
     * 
     * Поскольку метод возвращает ссылку интерфейсного типа, можно возвращать объект
     * любого из классов, реализующих этот интерфейс. В последующих работах в код
     * будет добавлена возможность выбора класса для создания экземпляра.
     */
    private TabulatedFunction(){

    }

    public static TabulatedFunction tabulate(Function function, double leftX, double rightX, int pointsCount) {

        if (leftX >= rightX - EPSILON) {
            throw new IllegalArgumentException("Left border must be less than right border");
        }

        if (pointsCount < 2) {
            throw new IllegalArgumentException("Here must be more than 2 points");
        }

        // это не мой код, я задолбалась это делать
        double domainLeft = function.getLeftDomainBorder();
        double domainRight = function.getRightDomainBorder();

        // leftX должен быть >= domainLeft
        if (leftX < domainLeft && Math.abs(leftX - domainLeft) > EPS) {
            throw new IllegalArgumentException("The left tabulation boundary ( " + leftX
                    + ") extends beyond the function's domain ( " + domainLeft + ").");
        }

        // rightX должен быть <= domainRight (с учетом EPS)
        if (rightX > domainRight && Math.abs(rightX - domainRight) > EPS) {
            throw new IllegalArgumentException(
                    "The right tabulation boundary (' + rightX + ') extends beyond the function's domain (' + domainRight + ').");
        }
    }

}
