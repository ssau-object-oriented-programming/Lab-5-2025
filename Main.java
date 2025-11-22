import functions.*;
import functions.basic.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        double[] data = {2, 4, 13, 21, 52};
        double[] data2 = {2, 4, 13, 21, 52};
        double[] data3 = {1, 3, 15, 21, 56};
        double[] data4 = {2, 4, 15, 21};

        ArrayTabulatedFunction a = new ArrayTabulatedFunction(1.0, 15.0, data);
        ArrayTabulatedFunction a2 = new ArrayTabulatedFunction(1.0, 15.0, data2);
        ArrayTabulatedFunction a3 = new ArrayTabulatedFunction(1.0, 15.0, data3);
        ArrayTabulatedFunction a4 = new ArrayTabulatedFunction(1.0, 15.0, data4);

        LinkedListTabulatedFunction b = new LinkedListTabulatedFunction(1.0, 15.0, data);
        LinkedListTabulatedFunction b2 = new LinkedListTabulatedFunction(1.0, 15.0, data2);
        LinkedListTabulatedFunction b3 = new LinkedListTabulatedFunction(1.0, 15.0, data3);
        LinkedListTabulatedFunction b4 = new LinkedListTabulatedFunction(1.0, 15.0, data4);

        System.out.println("equals");
        System.out.println(" a, a3 " + a.equals(a3) + " разные точки");
        System.out.println("a, a4 " + a.equals(a4) + " разное количество точек");
        System.out.println("b, a " + b.equals(a) + " массив и список, одинаковые точки ");
        System.out.println("a, b3 " + a.equals(b3) + " массив и список, разные точки");
        System.out.println("a, a2 " + a.equals(a2) + " одинаковые точки");

        System.out.println("hashCode");
        System.out.println("a: " + a.hashCode());
        System.out.println("a2: " + a2.hashCode());
        System.out.println("a3: " + a3.hashCode());
        System.out.println("a4: " + a4.hashCode());
        System.out.println("b: " + b.hashCode());
        System.out.println("b2: " + b2.hashCode());
        System.out.println("b3: " + b3.hashCode());
        System.out.println("b4: " + b4.hashCode());

        System.out.println("Согласованность equals,hashCode");
        System.out.println(" равные a.equals(a2): " + a.equals(a2) + " , hash : " + (a.hashCode() == a2.hashCode()));
        System.out.println("разные a.equals(a3): " + a.equals(a3) + " , hash : " + (a.hashCode() != a3.hashCode()));

        System.out.println("Изменение хэш-кода");
        double origY = a.getPointY(1);
        System.out.println("Исходный hashCode " + a.hashCode());
        a.setPointY(1, origY + 0.007);
        System.out.println("hashCode после изменения Y: " + a.hashCode());
        a.setPointY(1, origY);
        System.out.println("hashCode после возврата исходного Y: " + a.hashCode());

        System.out.println("clone");

        ArrayTabulatedFunction aClon = (ArrayTabulatedFunction) a.clone();
        System.out.println("a clone " + a.equals(aClon));

        double y = a.getPointY(1);
        a.setPointY(1, y + 5);
        System.out.println("После изменения a clone: " + a.equals(aClon));
        System.out.println("a.y1 " + a.getPointY(1) + " clobe y1 " + aClon.getPointY(1));
        a.setPointY(1, y);

        LinkedListTabulatedFunction bClon = (LinkedListTabulatedFunction) b.clone();
        System.out.println("b clone " + b.equals(bClon));

        y = b.getPointY(1);
        b.setPointY(1, y + 5);
        System.out.println("После изменения b clone " + b.equals(bClon));
        System.out.println("b.y1 " + b.getPointY(1) + " clone y1 " + bClon.getPointY(1));
    }
}


