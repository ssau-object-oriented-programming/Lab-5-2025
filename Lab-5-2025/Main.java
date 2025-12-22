import functions.*;

public class Main {
    public static void main(String[] args) {

        FunctionPoint p1 = new FunctionPoint(1.1, -7.5);
        FunctionPoint p2 = new FunctionPoint(2.2, 3.3);
        FunctionPoint p3 = new FunctionPoint(3.3, 4.4);

        System.out.println("Точка toString: " + p1);
        System.out.println("Точка equals self: " + p1.equals(new FunctionPoint(1.1, -7.5)));
        System.out.println("Точка hashCodes: " + p1.hashCode() + ", " + new FunctionPoint(1.1, -7.5).hashCode());

        FunctionPoint[] arr = new FunctionPoint[] { p1, p2, p3 };
        ArrayTabulatedFunction atf = new ArrayTabulatedFunction(arr);
        LinkedListTabulatedFunction ltf = new LinkedListTabulatedFunction(arr);

        System.out.println("\n toString: " + atf);
        System.out.println("Связный список toString: " + ltf);

        System.out.println("Equals (массив vs связный список): " + atf.equals(ltf));
        System.out.println("HashCodes: atf=" + atf.hashCode() + " ltf=" + ltf.hashCode());

        ArrayTabulatedFunction atfClone = (ArrayTabulatedFunction) atf.clone();
        LinkedListTabulatedFunction ltfClone = (LinkedListTabulatedFunction) ltf.clone();

        System.out.println("\nКлонированный equals исходный: " + atf.equals(atfClone) + ", " + ltf.equals(ltfClone));

        try {
            atf.setPointY(0, 999.0);
            ltf.setPointY(0, 888.0);
        } catch (Exception e) {
            System.out.println("Ошибка при изменении точки: " + e.getMessage());
        }
        System.out.println("После изменения: исходный atf=" + atf);
        System.out.println("После изменения: клонированный atfClone=" + atfClone);
        System.out.println("После изменения: исходный ltf=" + ltf);
        System.out.println("После изменения: клонированный ltfClone=" + ltfClone);
    }
}
