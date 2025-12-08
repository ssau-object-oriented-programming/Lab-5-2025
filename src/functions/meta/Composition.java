package functions.meta;

import functions.Function;

public class Composition implements Function {
    private Function f1, f2;

    public Composition(Function f1, Function f2) {
        this.f1 = f1;
        this.f2 = f2;
    }

    @Override
    public double getLeftDomainBorder() {
        // Область определения композиции f2(f1(x)) - это те x,
        // для которых f1(x) находится в области определения f2
        double left = f1.getLeftDomainBorder();
        double right = f1.getRightDomainBorder();

        // Ищем минимальный x, для которого f1(x) в области определения f2
        for (double x = left; x <= right; x += (right - left) / 1000.0) {
            double innerValue = f1.getFunctionValue(x);
            if (!Double.isNaN(innerValue) &&
                    innerValue >= f2.getLeftDomainBorder() &&
                    innerValue <= f2.getRightDomainBorder()) {
                return x;
            }
        }
        return Double.NaN;
    }

    @Override
    public double getRightDomainBorder() {
        double left = f1.getLeftDomainBorder();
        double right = f1.getRightDomainBorder();

        // Ищем максимальный x, для которого f1(x) в области определения f2
        for (double x = right; x >= left; x -= (right - left) / 1000.0) {
            double innerValue = f1.getFunctionValue(x);
            if (!Double.isNaN(innerValue) &&
                    innerValue >= f2.getLeftDomainBorder() &&
                    innerValue <= f2.getRightDomainBorder()) {
                return x;
            }
        }
        return Double.NaN;
    }

    @Override
    public double getFunctionValue(double x) {
        if (Double.isNaN(getLeftDomainBorder()) || Double.isNaN(getRightDomainBorder())) {
            return Double.NaN;
        }

        if (x < getLeftDomainBorder() - 1e-9 || x > getRightDomainBorder() + 1e-9) {
            return Double.NaN;
        }

        double innerValue = f1.getFunctionValue(x);
        if (Double.isNaN(innerValue)) {
            return Double.NaN;
        }

        if (innerValue < f2.getLeftDomainBorder() || innerValue > f2.getRightDomainBorder()) {
            return Double.NaN;
        }

        return f2.getFunctionValue(innerValue);
    }
}