package ee.cypher.cipher;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class Rot13CipherTest {
    
    private Rot13Cipher cipher;
    
    @BeforeEach
    void setUp() {
        cipher = new Rot13Cipher();
    }
    
    @Test
    @DisplayName("Encrypt lowercase letters")
    void encryptLowercase() {
        assertEquals("uryyb", cipher.encrypt("hello"));
        assertEquals("jbeyq", cipher.encrypt("world"));
        assertEquals("nopqrstuvwxyzabcdefghijklm", cipher.encrypt("abcdefghijklmnopqrstuvwxyz"));
    }
    
    @Test
    @DisplayName("Encrypt uppercase letters")
    void encryptUppercase() {
        assertEquals("URYYB", cipher.encrypt("HELLO"));
        assertEquals("JBEYQ", cipher.encrypt("WORLD"));
        assertEquals("NOPQRSTUVWXYZABCDEFGHIJKLM", cipher.encrypt("ABCDEFGHIJKLMNOPQRSTUVWXYZ"));
    }
    
    @Test
    @DisplayName("Encrypt mixed case")
    void encryptMixedCase() {
        assertEquals("Uryyb Jbeyq", cipher.encrypt("Hello World"));
        assertEquals("GrFgVaT", cipher.encrypt("TeStInG"));
    }
    
    @Test
    @DisplayName("ROT13 is symmetric - encrypt twice returns original")
    void symmetricProperty() {
        String original = "Hello World 123!";
        String encrypted = cipher.encrypt(original);
        String decrypted = cipher.encrypt(encrypted);
        assertEquals(original, decrypted);
    }
    
    @Test
    @DisplayName("Encrypt and decrypt produce same result")
    void encryptEqualsDecrypt() {
        String text = "Test Message";
        assertEquals(cipher.encrypt(text), cipher.decrypt(text));
    }
    
    @Test
    @DisplayName("Numbers are preserved")
    void preserveNumbers() {
        assertEquals("grfg123grfg", cipher.encrypt("test123test"));
        assertEquals("0123456789", cipher.encrypt("0123456789"));
    }
    
    @Test
    @DisplayName("Punctuation is preserved")
    void preservePunctuation() {
        assertEquals("Uryyb, Jbeyq!", cipher.encrypt("Hello, World!"));
        assertEquals("Grfg? Lrf.", cipher.encrypt("Test? Yes."));
        assertEquals("@#$%^&*()", cipher.encrypt("@#$%^&*()"));
    }
    
    @Test
    @DisplayName("Spaces are preserved")
    void preserveSpaces() {
        assertEquals("n o p", cipher.encrypt("a b c"));
        assertEquals("   ", cipher.encrypt("   "));
    }
    
    @Test
    @DisplayName("Estonian special characters are preserved")
    void preserveEstonianCharacters() {
        assertEquals("äöüõ", cipher.encrypt("äöüõ"));
        assertEquals("ÄÖÜÕ", cipher.encrypt("ÄÖÜÕ"));
        assertEquals("Grer äöüõ grfg", cipher.encrypt("Tere äöüõ test"));
    }
    
    @Test
    @DisplayName("Empty string returns empty string")
    void emptyString() {
        assertEquals("", cipher.encrypt(""));
        assertEquals("", cipher.decrypt(""));
    }
    
    @Test
    @DisplayName("Null input returns null")
    void nullInput() {
        assertNull(cipher.encrypt(null));
        assertNull(cipher.decrypt(null));
    }
    
    @Test
    @DisplayName("getName returns ROT13")
    void getName() {
        assertEquals("ROT13", cipher.getName());
    }
    
    @Test
    @DisplayName("getDescription returns non-empty string")
    void getDescription() {
        assertNotNull(cipher.getDescription());
        assertFalse(cipher.getDescription().isEmpty());
    }
    
    @Test
    @DisplayName("getExample returns valid example")
    void getExample() {
        assertNotNull(cipher.getExample());
        assertTrue(cipher.getExample().contains("Hello"));
        assertTrue(cipher.getExample().contains("Uryyb"));
    }
}

