public class Triangle {

	private double a;
	private double b;
	private double c;

	public Triangle(double a, double b, double c) {
		this.a = a;
		this.b = b;
		this.c = c;
	}

	public int isTriangle() {

		if ((a + b <= c) || (a + c <= b) || (b + c <= a)) {
			return -1;
		}

		if (a == b && b == c) {
			return 2;
		}

		if (a == b || a == c || b == c) {
			return 1;
		}

		return 0;
	}
}
