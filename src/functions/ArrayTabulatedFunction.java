package functions;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class ArrayTabulatedFunction
        implements TabulatedFunction, Externalizable, Cloneable {

    private FunctionPoint[] points;
    private int size;
    private static final double EPSILON = 1e-9;

    public ArrayTabulatedFunction() {
        // обязательно для Externalizable
    }

    public ArrayTabulatedFunction(double leftX, double rightX, int pointsCount) {
        if (leftX >= rightX || pointsCount < 2)
            throw new IllegalArgumentException();
        size = pointsCount;
        points = new FunctionPoint[size];
        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < size; i++)
            points[i] = new FunctionPoint(leftX + i * step, 0);
    }

    public ArrayTabulatedFunction(double leftX, double rightX, double[] values) {
        if (leftX >= rightX || values.length < 2)
            throw new IllegalArgumentException();
        size = values.length;
        points = new FunctionPoint[size];
        double step = (rightX - leftX) / (size - 1);
        for (int i = 0; i < size; i++)
            points[i] = new FunctionPoint(leftX + i * step, values[i]);
    }

    public ArrayTabulatedFunction(FunctionPoint[] sourcePoints) {
        if (sourcePoints.length < 2)
            throw new IllegalArgumentException("Мало точек");
        for (int i = 0; i < sourcePoints.length - 1; i++)
            if (sourcePoints[i].getX() >= sourcePoints[i + 1].getX())
                throw new IllegalArgumentException("Точки должны быть упорядочены по X");
        size = sourcePoints.length;
        points = new FunctionPoint[size];
        for (int i = 0; i < size; i++)
            points[i] = new FunctionPoint(sourcePoints[i]);
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(size);
        for (int i = 0; i < size; i++) {
            out.writeDouble(points[i].getX());
            out.writeDouble(points[i].getY());
        }
    }

    @Override
    public void readExternal(ObjectInput in)
            throws IOException, ClassNotFoundException {
        size = in.readInt();
        points = new FunctionPoint[size];
        for (int i = 0; i < size; i++)
            points[i] = new FunctionPoint(in.readDouble(), in.readDouble());
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
    }

    @Override
    public int getPointsCount() {
        return size;
    }

    @Override
    public FunctionPoint getPoint(int index) {
        checkIndex(index);
        return new FunctionPoint(points[index]);
    }

    @Override
    public void setPoint(int index, FunctionPoint point)
            throws InappropriateFunctionPointException {
        checkIndex(index);
        if ((index > 0 && point.getX() <= points[index - 1].getX()) ||
                (index < size - 1 && point.getX() >= points[index + 1].getX()))
            throw new InappropriateFunctionPointException();
        points[index] = new FunctionPoint(point);
    }

    @Override
    public double getPointX(int index) {
        return getPoint(index).getX();
    }

    @Override
    public double getPointY(int index) {
        return getPoint(index).getY();
    }

    @Override
    public void setPointX(int index, double x)
            throws InappropriateFunctionPointException {
        setPoint(index, new FunctionPoint(x, getPointY(index)));
    }

    @Override
    public void setPointY(int index, double y) {
        points[index].setY(y);
    }

    @Override
    public void addPoint(FunctionPoint point)
            throws InappropriateFunctionPointException {
        int index = 0;
        while (index < size && points[index].getX() < point.getX())
            index++;

        if (index < size &&
                Math.abs(points[index].getX() - point.getX()) < EPSILON)
            throw new InappropriateFunctionPointException();

        FunctionPoint[] newPoints = new FunctionPoint[size + 1];
        System.arraycopy(points, 0, newPoints, 0, index);
        newPoints[index] = new FunctionPoint(point);
        System.arraycopy(points, index, newPoints, index + 1, size - index);

        points = newPoints;
        size++;
    }

    @Override
    public void deletePoint(int index) {
        if (size <= 2)
            throw new IllegalStateException("Нельзя удалить последнюю точку");
        checkIndex(index);
        System.arraycopy(points, index + 1, points, index, size - index - 1);
        size--;
    }

    @Override
    public double getLeftDomainBorder() {
        return points[0].getX();
    }

    @Override
    public double getRightDomainBorder() {
        return points[size - 1].getX();
    }

    @Override
    public double getFunctionValue(double x) {
        if (x < getLeftDomainBorder() || x > getRightDomainBorder())
            return Double.NaN;
        for (int i = 0; i < size - 1; i++) {
            double x1 = points[i].getX();
            double x2 = points[i + 1].getX();
            if (x >= x1 && x <= x2)
                return points[i].getY()
                        + (points[i + 1].getY() - points[i].getY())
                        * (x - x1) / (x2 - x1);
        }
        return Double.NaN;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < size; i++) {
            sb.append(points[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ArrayTabulatedFunction other = (ArrayTabulatedFunction) o;
        if (size != other.size) return false;
        for (int i = 0; i < size; i++)
            if (!points[i].equals(other.points[i]))
                return false;
        return true;
    }

    @Override
    public int hashCode() {
        int hash = size;
        for (int i = 0; i < size; i++)
            hash ^= points[i].hashCode();
        return hash;
    }

    @Override
    public TabulatedFunction clone() {
        return new ArrayTabulatedFunction(points);
    }
}
