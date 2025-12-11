package ee.cypher.util;

public final class CharacterUtils {
    
    public static final int ALPHABET_SIZE = 26;
    
    private CharacterUtils() {}
    
    public static boolean isLatinUppercase(char c) {
        return c >= 'A' && c <= 'Z';
    }
    
    public static boolean isLatinLowercase(char c) {
        return c >= 'a' && c <= 'z';
    }
    
    public static boolean isLatinLetter(char c) {
        return isLatinUppercase(c) || isLatinLowercase(c);
    }
}

