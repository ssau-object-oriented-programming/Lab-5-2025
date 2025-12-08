package functions.basic;

public class Tan extends TrigonometricFunction {
    @Override
    public double getFunctionValue(double x) {
        // Избегаем точек, где cos(x) = 0
        if (Math.abs(Math.cos(x)) < 1e-10) {
            return Double.NaN;
        }
        return Math.tan(x);
    }
}