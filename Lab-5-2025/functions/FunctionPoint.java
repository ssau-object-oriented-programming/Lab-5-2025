package functions;

public class FunctionPoint implements Cloneable {
	private double x;
	private double y;

	public FunctionPoint(double x, double y) {
		this.x = x;
		this.y = y;
	}

	public FunctionPoint(FunctionPoint point) {
		this(point.x, point.y);
	}

	public FunctionPoint() {
		this(0.0, 0.0);
	}

	public double getX() {
		return x;
	}

	public void setX(double x) {
		this.x = x;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}

	@Override
	public String toString() {
		return "(" + x + "; " + y + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof FunctionPoint)) return false;
		FunctionPoint p = (FunctionPoint) o;
		return Double.compare(this.x, p.x) == 0 && Double.compare(this.y, p.y) == 0;
	}

	@Override
	public int hashCode() {
		long bx = Double.doubleToLongBits(x);
		long by = Double.doubleToLongBits(y);
		int hx = (int) (bx ^ (bx >>> 32));
		int hy = (int) (by ^ (by >>> 32));
		return hx ^ hy;
	}

	@Override
	public Object clone() {
		try {
			return super.clone();
		} catch (CloneNotSupportedException e) {
			return new FunctionPoint(this);
		}
	}
}


