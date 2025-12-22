package functions;

import java.io.Serializable;

public class ArrayTabulatedFunction implements TabulatedFunction, Serializable, Cloneable {
	private static final long serialVersionUID = 1L;

	private FunctionPoint[] points;
	private int size;

	public ArrayTabulatedFunction(FunctionPoint[] points) {
		if (points == null || points.length < 2) {
			throw new IllegalArgumentException("points должно содержать минимум 2 элемента");
		}
		for (int i = 1; i < points.length; i++) {
			if (points[i].getX() <= points[i - 1].getX()) {
				throw new IllegalArgumentException("points должно быть упорядочено по возрастанию x");
			}
		}
		this.size = points.length;
		this.points = new FunctionPoint[size];
		for (int i = 0; i < size; i++) {
			this.points[i] = new FunctionPoint(points[i]);
		}
	}

	public ArrayTabulatedFunction(double leftX, double rightX, double[] values) {
		if (leftX >= rightX) throw new IllegalArgumentException("leftX должно быть < rightX");
		if (values == null || values.length < 2) throw new IllegalArgumentException("values должно содержать минимум 2 элемента");
		int n = values.length;
		this.points = new FunctionPoint[n];
		this.size = n;
		double step = (rightX - leftX) / (n - 1);
		for (int i = 0; i < n; i++) {
			double x = leftX + i * step;
			this.points[i] = new FunctionPoint(x, values[i]);
		}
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
		if (x < getLeftDomainBorder() || x > getRightDomainBorder()) return Double.NaN;
		for (int i = 0; i < size; i++) {
			if (Double.compare(points[i].getX(), x) == 0) return points[i].getY();
		}
		for (int i = 0; i < size - 1; i++) {
			double x0 = points[i].getX();
			double x1 = points[i + 1].getX();
			if (x >= x0 && x <= x1) {
				double y0 = points[i].getY();
				double y1 = points[i + 1].getY();
				return y0 + (y1 - y0) * (x - x0) / (x1 - x0);
			}
		}
		return Double.NaN;
	}

	@Override
	public int getPointsCount() {
		return size;
	}

	@Override
	public FunctionPoint getPoint(int index) throws FunctionPointIndexOutOfBoundsException {
		checkIndex(index);
		return new FunctionPoint(points[index]);
	}

	@Override
	public void setPoint(int index, FunctionPoint point) throws FunctionPointIndexOutOfBoundsException, InappropriateFunctionPointException {
		checkIndex(index);
		double left = (index == 0) ? Double.NEGATIVE_INFINITY : points[index - 1].getX();
		double right = (index == size - 1) ? Double.POSITIVE_INFINITY : points[index + 1].getX();
		if (point.getX() <= left || point.getX() >= right) throw new InappropriateFunctionPointException("Point x находится за пределами допустимого интервала");
		points[index] = new FunctionPoint(point);
	}

	@Override
	public double getPointX(int index) throws FunctionPointIndexOutOfBoundsException {
		checkIndex(index);
		return points[index].getX();
	}

	@Override
	public void setPointX(int index, double x) throws FunctionPointIndexOutOfBoundsException, InappropriateFunctionPointException {
		checkIndex(index);
		double left = (index == 0) ? Double.NEGATIVE_INFINITY : points[index - 1].getX();
		double right = (index == size - 1) ? Double.POSITIVE_INFINITY : points[index + 1].getX();
		if (x <= left || x >= right) throw new InappropriateFunctionPointException("New x находится за пределами допустимого интервала");
		points[index].setX(x);
	}

	@Override
	public double getPointY(int index) throws FunctionPointIndexOutOfBoundsException {
		checkIndex(index);
		return points[index].getY();
	}

	@Override
	public void setPointY(int index, double y) throws FunctionPointIndexOutOfBoundsException {
		checkIndex(index);
		points[index].setY(y);
	}

	@Override
	public void deletePoint(int index) throws FunctionPointIndexOutOfBoundsException {
		if (size <= 2) throw new IllegalStateException("Невозможно удалить точку: должно быть минимум 3 точки");
		checkIndex(index);
		int numMoved = size - index - 1;
		if (numMoved > 0) System.arraycopy(points, index + 1, points, index, numMoved);
		points[size - 1] = null;
		size--;
	}

	@Override
	public void addPoint(FunctionPoint point) throws InappropriateFunctionPointException {
		for (int i = 0; i < size; i++) {
			if (Double.compare(points[i].getX(), point.getX()) == 0) throw new InappropriateFunctionPointException("Point с таким x уже существует");
		}
		int pos = 0;
		while (pos < size && points[pos].getX() < point.getX()) pos++;
		if (size >= points.length) {
			int newCapacity = Math.max(points.length * 2, points.length + 1);
			FunctionPoint[] newArr = new FunctionPoint[newCapacity];
			System.arraycopy(points, 0, newArr, 0, size);
			points = newArr;
		}
		if (size - pos > 0) System.arraycopy(points, pos, points, pos + 1, size - pos);
		points[pos] = new FunctionPoint(point);
		size++;
	}

	private void checkIndex(int index) throws FunctionPointIndexOutOfBoundsException {
		if (index < 0 || index >= size) throw new FunctionPointIndexOutOfBoundsException("Индекс находится за пределами допустимого диапазона: " + index);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("{");
		for (int i = 0; i < size; i++) {
			sb.append(points[i].toString());
			if (i < size - 1) sb.append(", ");
		}
		sb.append("}");
		return sb.toString();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof TabulatedFunction)) return false;
		TabulatedFunction tf = (TabulatedFunction) o;
		if (tf.getPointsCount() != this.getPointsCount()) return false;
		if (o instanceof ArrayTabulatedFunction) {
			ArrayTabulatedFunction atf = (ArrayTabulatedFunction) o;
			for (int i = 0; i < size; i++) {
				try {
					FunctionPoint p = atf.getPoint(i);
					if (!points[i].equals(p)) return false;
				} catch (FunctionPointIndexOutOfBoundsException e) {
					return false;
				}
			}
			return true;
		}
		for (int i = 0; i < size; i++) {
			try {
				FunctionPoint p = tf.getPoint(i);
				if (!points[i].equals(p)) return false;
			} catch (FunctionPointIndexOutOfBoundsException e) {
				return false;
			}
		}
		return true;
	}

	@Override
	public int hashCode() {
		int h = size;
		for (int i = 0; i < size; i++) {
			h ^= points[i].hashCode();
		}
		return h;
	}

	@Override
	public Object clone() {
		FunctionPoint[] pts = new FunctionPoint[size];
		for (int i = 0; i < size; i++) {
			pts[i] = (FunctionPoint) points[i].clone();
		}
		return new ArrayTabulatedFunction(pts);
	}
}


