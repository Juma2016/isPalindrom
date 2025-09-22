package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class IsPalindromTest {
    @Test
        void testAvaliableIsPalindrome() {

            assertTrue(IsPalindrom.isPalindrome("aha"));
            assertTrue(IsPalindrom.isPalindrome("anna"));

        }
    @Test
        void testNotAvaliableIsPalindrome(){
            assertFalse(IsPalindrom.isPalindrome("hallo"));
            assertFalse(IsPalindrom.isPalindrome("welcome"));
        }
}
