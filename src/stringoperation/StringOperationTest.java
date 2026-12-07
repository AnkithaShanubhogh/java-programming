package stringoperation;
import org.junit.Test;
import static org.junit.Assert.*;

public class StringOperationTest {

    StringOperation ops = new StringOperation();

    @Test
    public void testGetLength() {
        assertEquals(5, ops.getLength("hello"));
        assertEquals(1, ops.getLength(""));
        assertEquals(7, ops.getLength("Welcome"));
    }

    @Test
    public void testToUpperCase() {
        assertEquals("HELLO", ops.toUpperCase("hello"));
        assertEquals("JAVA", ops.toUpperCase("java"));
    }

    @Test
    public void testToLowerCase() {
        assertEquals("hello", ops.toLowerCase("HELLO"));
        assertEquals("java", ops.toLowerCase("JAVA"));
    }

    @Test
    public void testReverseString() {
        assertEquals("olleh", ops.reverseString("hello"));
        assertEquals("avaJ", ops.reverseString("Java"));
    }

    @Test
    public void testIsPalindrome() {
        assertTrue(ops.isPalindrome("madam"));
        assertTrue(ops.isPalindrome("Madam"));
        assertTrue(ops.isPalindrome("level"));
        assertFalse(ops.isPalindrome("hello"));
        assertTrue(ops.isPalindrome("java"));
    }
}