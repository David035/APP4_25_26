package athleat.firebase.app4_25_26;

import org.junit.Test;

import static org.junit.Assert.*;

import java.math.BigInteger;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {

    @Test
    public void validSignedFiveDigitNumber_acceptsExpectedValues() {
        assertTrue(OperationCalculator.isValidSignedFiveDigitNumber("12345"));
        assertTrue(OperationCalculator.isValidSignedFiveDigitNumber("-99999"));
        assertFalse(OperationCalculator.isValidSignedFiveDigitNumber("123456"));
        assertFalse(OperationCalculator.isValidSignedFiveDigitNumber("12.3"));
    }

    @Test
    public void formatDouble_removesUnneededZeros() {
        assertEquals("3", OperationCalculator.formatDouble(3.0));
        assertEquals("3.5", OperationCalculator.formatDouble(3.5));
    }

    @Test
    public void combinations_returnsCorrectValue() {
        assertEquals(new BigInteger("10"), OperationCalculator.combinations(5, 2));
    }

    @Test(expected = IllegalArgumentException.class)
    public void combinations_throwsForInvalidInputs() {
        OperationCalculator.combinations(3, 5);
    }
}