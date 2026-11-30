import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TriangleTest {

    // Khong phai tam giac: a + b <= c
    @Test
    public void testNotTriangleAB() {
        assertEquals(-1, new Triangle(1, 2, 5).isTriangle());
    }

    // Khong phai tam giac: a + c <= b
    @Test
    public void testNotTriangleAC() {
        assertEquals(-1, new Triangle(1, 5, 2).isTriangle());
    }

    // Khong phai tam giac: b + c <= a
    @Test
    public void testNotTriangleBC() {
        assertEquals(-1, new Triangle(5, 1, 2).isTriangle());
    }

    // Tam giac deu
    @Test
    public void testEquilateralTriangle() {
        assertEquals(2, new Triangle(3, 3, 3).isTriangle());
    }

    // Tam giac can tai cac vi tri khac nhau
    @Test
    public void testIsoscelesTriangleAB() {
        assertEquals(1, new Triangle(5, 5, 3).isTriangle());
    }

    @Test
    public void testIsoscelesTriangleAC() {
        assertEquals(1, new Triangle(5, 3, 5).isTriangle());
    }

    @Test
    public void testIsoscelesTriangleBC() {
        assertEquals(1, new Triangle(3, 5, 5).isTriangle());
    }

    // Tam giac thuong
    @Test
    public void testNormalTriangle() {
        assertEquals(0, new Triangle(3, 4, 5).isTriangle());
    }
}
