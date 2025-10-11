import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyStackTest {

    @Test
    void testThatStackIsEmpty() {
        MyStack stack = new MyStack();
        assertTrue(stack.isEmpty());
    }

    @Test
    void testToPushElement() {
        MyStack stack = new MyStack();
        stack.push("Fareed");
        assertFalse(stack.isEmpty());
    }

    @Test
    void testToPopElement() {
        MyStack stack = new MyStack();
        stack.push("Fareed");
        assertEquals("Fareed", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void testToTestLastInFirstOutOrder() {
        MyStack stack = new MyStack();
        stack.push("Fareed");
        stack.push("ola");
        assertEquals("ola", stack.pop());
        assertEquals("Fareed", stack.pop());
    }

    @Test
    void testToPopEmptyAndReturnsNull() {
        MyStack stack = new MyStack();
        assertNull(stack.pop());
    }
}
