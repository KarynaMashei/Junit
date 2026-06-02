import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MethodsJunitTest {

    @Test
    public void testIsPalindrome() {
        assertFalse(MethodsForTest.isPalindrome("hello"));
        assertTrue(MethodsForTest.isPalindrome("level"));
        assertTrue(MethodsForTest.isPalindrome("Name now one man"));
    }

    @Test
    public void testInsertFrom() {
        assertEquals("Hello my world", MethodsForTest.insertFrom("Hello world", 6, "my "));
        assertEquals("Hello world", MethodsForTest.insertFrom("world", 0, "Hello "));
    }
}