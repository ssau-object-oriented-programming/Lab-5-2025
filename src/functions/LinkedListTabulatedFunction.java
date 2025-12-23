package functions;

import java.io.*;
import java.util.Objects;

public class LinkedListTabulatedFunction
        implements TabulatedFunction, Serializable, Cloneable {

    private static final long serialVersionUID = 1L;
    private static final double EPSILON = 1e-9;

    private transient FunctionNode head;
    private int pointcount;

    private static class FunctionNode implements Serializable {
        private static final long serialVersionUID = 1L;

        FunctionPoint point;
        transient FunctionNode prev;
        transient FunctionNode next;

        FunctionNode(FunctionPoint point) {
            this.point = point;
        }
    }

    public LinkedListTabulatedFunction() {
        head = new FunctionNode(null);
        head.prev = head;
        head.next = head;
        pointcount = 0;
    }

    public LinkedListTabulatedFunction(double leftX, double rightX, int pointsCount) {
        this();
        if (leftX >= rightX || pointsCount < 2)
            throw new IllegalArgumentException();

        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++)
            addNodeToTail(new FunctionPoint(leftX + i * step, 0));
    }

    public LinkedListTabulatedFunction(FunctionPoint[] points) {
        this();
        if (points.length < 2)
            throw new IllegalArgumentException();

        for (int i = 0; i < points.length - 1; i++)
            if (points[i].getX() >= points[i + 1].getX())
                throw new IllegalArgumentException("Points must be ordered by X");

        for (FunctionPoint p : points)
            addNodeToTail(new FunctionPoint(p));
    }

    private void addNodeToTail(FunctionPoint point) {
        FunctionNode node = new FunctionNode(point);
        node.prev = head.prev;
        node.next = head;
        head.prev.next = node;
        head.prev = node;
        pointcount++;
    }

    private FunctionNode getNodeByIndex(int index) {
        if (index < 0 || index >= pointcount)
            throw new IndexOutOfBoundsException();

        FunctionNode current;
        if (index < pointcount / 2) {
            current = head.next;
            for (int i = 0; i < index; i++)
                current = current.next;
        } else {
            current = head.prev;
            for (int i = pointcount - 1; i > index; i--)
                current = current.prev;
        }
        return current;
    }

    // ---------------- TabulatedFunction ----------------

    @Override
    public int getPointsCount() {
        return pointcount;
    }

    @Override
    public FunctionPoint getPoint(int index) {
        return new FunctionPoint(getNodeByIndex(index).point);
    }

    @Override
    public double getPointX(int index) {
        return getNodeByIndex(index).point.getX();
    }

    @Override
    public double getPointY(int index) {
        return getNodeByIndex(index).point.getY();
    }

    @Override
    public void setPoint(int index, FunctionPoint point)
            throws InappropriateFunctionPointException {

        if ((index > 0 && point.getX() <= getPointX(index - 1)) ||
                (index < pointcount - 1 && point.getX() >= getPointX(index + 1)))
            throw new InappropriateFunctionPointException();

        getNodeByIndex(index).point = new FunctionPoint(point);
    }

    @Override
    public void setPointX(int index, double x)
            throws InappropriateFunctionPointException {
        setPoint(index, new FunctionPoint(x, getPointY(index)));
    }

    @Override
    public void setPointY(int index, double y) {
        getNodeByIndex(index).point.setY(y);
    }

    @Override
    public void addPoint(FunctionPoint point)
            throws InappropriateFunctionPointException {

        FunctionNode current = head.next;
        int index = 0;

        while (current != head && current.point.getX() < point.getX()) {
            current = current.next;
            index++;
        }

        if (current != head &&
                Math.abs(current.point.getX() - point.getX()) < EPSILON)
            throw new InappropriateFunctionPointException();

        addNodeByIndex(index, new FunctionPoint(point));
    }

    private void addNodeByIndex(int index, FunctionPoint point) {
        if (index == pointcount) {
            addNodeToTail(point);
            return;
        }

        FunctionNode current = getNodeByIndex(index);
        FunctionNode node = new FunctionNode(point);

        node.prev = current.prev;
        node.next = current;
        current.prev.next = node;
        current.prev = node;
        pointcount++;
    }

    @Override
    public void deletePoint(int index) {
        if (pointcount <= 2)
            throw new IllegalStateException("Cannot delete last point");

        FunctionNode node = getNodeByIndex(index);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        pointcount--;
    }

    @Override
    public double getLeftDomainBorder() {
        return head.next.point.getX();
    }

    @Override
    public double getRightDomainBorder() {
        return head.prev.point.getX();
    }

    @Override
    public double getFunctionValue(double x) {
        FunctionNode current = head.next;
        while (current.next != head) {
            double x1 = current.point.getX();
            double x2 = current.next.point.getX();
            if (x >= x1 && x <= x2)
                return current.point.getY()
                        + (current.next.point.getY() - current.point.getY())
                        * (x - x1) / (x2 - x1);
            current = current.next;
        }
        return Double.NaN;
    }

    // ---------------- Object methods ----------------

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        FunctionNode current = head.next;
        while (current != head) {
            sb.append(current.point);
            if (current.next != head)
                sb.append(", ");
            current = current.next;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TabulatedFunction other)) return false;
        if (pointcount != other.getPointsCount()) return false;

        for (int i = 0; i < pointcount; i++)
            if (!getPoint(i).equals(other.getPoint(i)))
                return false;

        return true;
    }

    @Override
    public int hashCode() {
        int hash = pointcount;
        FunctionNode current = head.next;
        while (current != head) {
            hash ^= current.point.hashCode();
            current = current.next;
        }
        return hash;
    }

    @Override
    public LinkedListTabulatedFunction clone() {
        LinkedListTabulatedFunction copy = new LinkedListTabulatedFunction();
        FunctionNode current = head.next;
        while (current != head) {
            copy.addNodeToTail(new FunctionPoint(current.point));
            current = current.next;
        }
        return copy;
    }

    // ---------------- Serialization ----------------

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.writeInt(pointcount);
        FunctionNode current = head.next;
        while (current != head) {
            out.writeObject(current.point);
            current = current.next;
        }
    }

    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {

        int count = in.readInt();
        head = new FunctionNode(null);
        head.prev = head;
        head.next = head;
        pointcount = 0;

        for (int i = 0; i < count; i++)
            addNodeToTail((FunctionPoint) in.readObject());
    }
}
