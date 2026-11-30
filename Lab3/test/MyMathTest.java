import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class MyMathTest {
    private MyMath tester;

    @Before
    public void setUp() {
        tester = new MyMath();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionIsThrown() {
        tester.multiply(1000, 5);
    }

    @Test
    public void testMultiply() {
        assertEquals("10 x 5 must be 50", 50, tester.multiply(10, 5));
    }
}
