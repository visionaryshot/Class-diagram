import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MyBracketCheckerTest {

    @Test
    public void testAllClosed() {

        String input = "{([])}";
        boolean result = BracketChecker.isBracketClosed(input);
        assertTrue(result, "Should return true when all brackets are closed properly");
    }

    @Test
    public void testNoneClosed() {

        String input = "{(";
        boolean result = BracketChecker.isBracketClosed(input);
        assertFalse(result, "Should return false when no brackets are closed");
    }



    @Test
    public void testSinglePairClosed() {
        String input = "()";
        boolean result = BracketChecker.isBracketClosed(input);
        assertTrue(result, "Should return true when one pair of brackets is closed");
    }
}
