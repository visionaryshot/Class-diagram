import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyQueueTest {

    @Test
    void testThatQueueIsEmpty() {
        MyQueue queue = new MyQueue();
        assertTrue(queue.isEmpty());
    }

    @Test
    void testToAddElementToQueue() {
        MyQueue queue = new MyQueue();
        queue.add("Ola");
        assertFalse(queue.isEmpty());
    }

    @Test
    void testRemoveEmptyReturnsNull() {
        MyQueue queue = new MyQueue();
        assertNull(queue.remove());

    }

    @Test
    void testToTestFirstInFirstOut() {

    }

}



