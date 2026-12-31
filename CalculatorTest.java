import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class CalculatorTest {
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5})
    public void testMultiplication(int value) {
        Calculator calculator = new Calculator();
        int result = calculator.multiply(value, 3);
        assertEquals(value * 3, result);
    }
}