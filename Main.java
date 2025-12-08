import functions.*;
import functions.basic.*;
import java.io.*;


public class Main {
    public static void main(String[] args) {

        //Машинный эпсилон
        double DEFAULT_EPSILON = 1e-9;

        //-------------------------------------------------------------------------------------------------------------
        Function sin = new Sin();
        Function cos = new Cos();
        FunctionPoint[] pointsCos = new FunctionPoint[10];
        FunctionPoint[] pointsSin = new FunctionPoint[10];

        for (int i = 0; i < 10; i++) {
            pointsCos[i] = new FunctionPoint(0.1 * i, cos.getFunctionValue(0.1 * i));
            pointsSin[i] = new FunctionPoint(0.1 * i, sin.getFunctionValue(0.1 * i));
        }

        TabulatedFunction tSin_array = new ArrayTabulatedFunction(pointsSin);
        TabulatedFunction tCos_array = new ArrayTabulatedFunction(pointsCos);
        TabulatedFunction tSin_list = new LinkedListTabulatedFunction(pointsSin);
        TabulatedFunction tCos_list = new LinkedListTabulatedFunction(pointsCos);

        //-------------------------------------------------------------------------------------------------------------
        System.out.println(tSin_array);
        System.out.println(tCos_list);

        System.out.println();

        //-------------------------------------------------------------------------------------------------------------
        System.out.println("tSin_array == tSin_list: " + tSin_array.equals(tSin_list));
        System.out.println("tCos_array == tCos_list: " + tCos_array.equals(tCos_list));
        System.out.println("tCos_array == tSin_list: " + tCos_array.equals(tSin_list));

        //-------------------------------------------------------------------------------------------------------------
        System.out.println("tSin_array.hashCode(): " + tSin_array.hashCode());
        System.out.println("tCos_array.hashCode(): " + tCos_array.hashCode());
        System.out.println("tSin_list.hashCode(): " + tSin_list.hashCode());
        System.out.println("tCos_list.hashCode(): " + tCos_list.hashCode());

        System.out.println("tSin_array.hashCode() == tSin_list.hashCode(): " + (tSin_array.hashCode() == tSin_list.hashCode()));

        System.out.println("tSin_array.hashCode(): " + tSin_array.hashCode());
        try {
            tSin_array.setPointX(1, 0.001);
        } catch (InappropriateFunctionPointException e) {}
        System.out.println("tSin_array.hashCode(): " + tSin_array.hashCode());

        //-------------------------------------------------------------------------------------------------------------

        TabulatedFunction arrayClone = (TabulatedFunction) tSin_array.clone();
        System.out.println("Исходный array: " + tSin_array);
        System.out.println("Клон array:     " + arrayClone);

        try {
            arrayClone.setPointX(1, 0.011);
        } catch (InappropriateFunctionPointException e) {}

        System.out.println("Исходный array: " + tSin_array);
        System.out.println("Клон array:     " + arrayClone);

    }
}
