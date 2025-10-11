import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PallindromeTest {

    @Test
    public void testHello() {
        String input = "hello";
        Pallindrome palindrome = new Pallindrome();

        boolean result = palindrome.isPalindrome(input);
        assertFalse(result, "hello is not a palindrome");
    }

    @Test
    public void testRaccar() {
        String input = "raccar";
        Pallindrome palindrome = new Pallindrome();

        boolean result = palindrome.isPalindrome(input);
        assertTrue(result, "raccar is a palindrome");
    }

    @Test
    public void testCohort() {
        String input = "cohort";
        Pallindrome palindrome = new Pallindrome();

        boolean result = palindrome.isPalindrome(input);
        assertFalse(result, "cohort is not a palindrome");
    }

    @Test
    public void testMom() {
        String input = "mom";
        Pallindrome palindrome = new Pallindrome();

        boolean result = palindrome.isPalindrome(input);
        assertTrue(result, "mom is a palindrome");
    }

    @Test
    public void testEmptyString() {
        String input = "";
        Pallindrome palindrome = new Pallindrome();

        boolean result = palindrome.isPalindrome(input);
        assertTrue(result, "empty string ");
    }
}