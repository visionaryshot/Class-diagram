import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MyListTest {

    @Test
    void testNewListIsEmpty() {
        MyList list = new MyList();
        assertEquals(0, list.size());
    }

    @Test
    void testAddSingleElement() {
        MyList list = new MyList();
        list.add("Emma");
        assertEquals(1, list.size());
        assertEquals("Emma", list.get(0));
    }

    @Test
    void testAddMultipleElements() {
        MyList list = new MyList();
        list.add("Emma");
        list.add("John");
        assertEquals(2, list.size());
        assertEquals("John", list.get(1));
    }

    @Test
    void testGetElementByIndex() {
        MyList list = new MyList();
        list.add("Emma");
        list.add("John");
        assertEquals("Emma", list.get(0));
        assertEquals("John", list.get(1));
    }

}