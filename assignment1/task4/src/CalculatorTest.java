import org.junit.*;
import static org.junit.Assert.*;

public class CalculatorTest {

    @Test
    public void testDivideTwoPositiveNumbers() {
        Calculator calculator = new Calculator();

        double expected = 2.0;
        double actual = calculator.divide(4.0, 2.0);
        assertEquals("Dividing 4.0 by 2.0 should return 2.0", expected, actual, 0.0001);

        expected = 2.0;
        actual = calculator.divide(10.0, 5.0);
        assertEquals("Dividing 10.0 by 5.0 should return 2.0", expected, actual, 0.0001);

        expected = 1.0;
        actual = calculator.divide(4.0, 4.0);
        assertEquals("Dividing 4.0 by 4.0 should return 1.0", expected, actual, 0.0001);

        expected = 10.0;
        actual = calculator.divide(100.0, 10.0);
        assertEquals("Dividing 100.0 by 10.0 should return 10.0", expected, actual, 0.0001);

        expected = 2.5;
        actual = calculator.divide(5.0, 2.0);
        assertEquals("Dividing 5.0 by 2.0 should return 2.5", expected, actual, 0.0001);

        expected = 3.3333;
        actual = calculator.divide(10.0, 3.0);
        assertEquals("Dividing 10.0 by 3.0 should return 3.3333", expected, actual, 0.0001);
    }

    @Test
    public void testDivideTwoNegativeNumbers() {
        Calculator calculator = new Calculator();

        double expected = 2.0;
        double actual = calculator.divide(-4.0, -2.0);
        assertEquals("Dividing -4.0 by -2.0 should return 2.0", expected, actual, 0.0001);

        expected = 2.0;
        actual = calculator.divide(-10.0, -5.0);
        assertEquals("Dividing -10.0 by -5.0 should return 2.0", expected, actual, 0.0001);

        expected = 1.0;
        actual = calculator.divide(-4.0, -4.0);
        assertEquals("Dividing -4.0 by -4.0 should return 1.0", expected, actual, 0.0001);

        expected = 10.0;
        actual = calculator.divide(-100.0, -10.0);
        assertEquals("Dividing -100.0 by -10.0 should return 10.0", expected, actual, 0.0001);

        expected = 2.5;
        actual = calculator.divide(-5.0, -2.0);
        assertEquals("Dividing -5.0 by -2.0 should return 2.5", expected, actual, 0.0001);
    }

    @Test
    public void testDividePositiveNegativeNumbers() {
        Calculator calculator = new Calculator();

        double expected = -2.0;
        double actual = calculator.divide(-4.0, 2.0);
        assertEquals("Dividing -4.0 by 2.0 should return -2.0", expected, actual, 0.0001);

        expected = -2.0;
        actual = calculator.divide(-10.0, 5.0);
        assertEquals("Dividing -10.0 by 5.0 should return -2.0", expected, actual, 0.0001);

        expected = -1.0;
        actual = calculator.divide(-4.0, 4.0);
        assertEquals("Dividing -4.0 by 4.0 should return -1.0", expected, actual, 0.0001);

        expected = -10.0;
        actual = calculator.divide(100.0, -10.0);
        assertEquals("Dividing 100.0 by -10.0 should return -10.0", expected, actual, 0.0001);

        expected = -2.5;
        actual = calculator.divide(5.0, -2.0);
        assertEquals("Dividing 5.0 by -2.0 should return -2.5", expected, actual, 0.0001);
    }

    @Test
    public void testDivideByZero() {
        Calculator calculator = new Calculator();

        Exception exception = assertThrows(ArithmeticException.class, () -> calculator.divide(4.0, 0.0));
        String expected = "Cannot divide by zero";
        String actual = exception.getMessage();
        assertEquals("Dividing by zero should throw an ArithmeticException with message 'Cannot divide by zero'",
                expected, actual);
    }

}