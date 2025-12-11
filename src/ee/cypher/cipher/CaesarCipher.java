package ee.cypher.cipher;

import ee.cypher.util.CharacterUtils;

public class CaesarCipher implements Cipher {
    
    private static final int DEFAULT_SHIFT = 5;
    private final int shift;
    
    public CaesarCipher() {
        this(DEFAULT_SHIFT);
    }
    
    public CaesarCipher(int shift) {
        this.shift = shift;
    }
    
    @Override
    public String encrypt(String text) {
        return process(text, true);
    }
    
    @Override
    public String decrypt(String text) {
        return process(text, false);
    }
    
    private String process(String text, boolean encrypt) {
        if (text == null) return null;
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            result.append(shiftCharacter(c, encrypt));
        }
        return result.toString();
    }
    
    private char shiftCharacter(char c, boolean encrypt) {
        if (CharacterUtils.isLatinUppercase(c)) {
            int offset = c - 'A';
            int newOffset = encrypt 
                ? (offset + shift) % CharacterUtils.ALPHABET_SIZE 
                : (offset - shift + CharacterUtils.ALPHABET_SIZE) % CharacterUtils.ALPHABET_SIZE;
            return (char) ('A' + newOffset);
        } else if (CharacterUtils.isLatinLowercase(c)) {
            int offset = c - 'a';
            int newOffset = encrypt 
                ? (offset + shift) % CharacterUtils.ALPHABET_SIZE 
                : (offset - shift + CharacterUtils.ALPHABET_SIZE) % CharacterUtils.ALPHABET_SIZE;
            return (char) ('a' + newOffset);
        }
        return c;
    }
    
    @Override
    public String getName() {
        return "Caesar (nihe " + shift + ")";
    }
    
    @Override
    public String getDescription() {
        return "Nihutab iga tähte " + shift + " positsiooni võrra. Krüpteerimine ja dekrüpteerimine on erinevad.";
    }
    
    @Override
    public String getExample() {
        return "'Hello' -> 'Mjqqt' (nihe 5)";
    }
}

