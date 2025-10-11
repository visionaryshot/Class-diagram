import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MySetTest {

    @Test
    void testThatSetIsEmpty() {
        MySet set = new MySet();
        assertEquals(0, set.size());
    }

    @Test
    void testToAddElement() {
        MySet set = new MySet();
        set.add("Fareed");
        assertTrue(set.contains("Fareed"));
        assertEquals(1, set.size());
    }

    @Test
    void testToMakeSureThereIsNoDuplicates() {
        MySet set = new MySet();
        set.add("Fareed");
        set.add("Fareed");
        assertEquals(1, set.size());
    }

    @Test
    void testThatResultIncludesItAfterAddition() {
        MySet set = new MySet();
        set.add("Ola");
        assertTrue(set.contains("Ola"));
        assertFalse(set.contains("grace"));
    }
}