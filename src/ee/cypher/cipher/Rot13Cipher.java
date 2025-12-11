package ee.cypher.cipher;

import ee.cypher.util.CharacterUtils;

public class Rot13Cipher implements Cipher {
    
    private static final int SHIFT = 13;
    
    @Override
    public String encrypt(String text) {
        return process(text);
    }
    
    @Override
    public String decrypt(String text) {
        return process(text);
    }
    
    private String process(String text) {
        if (text == null) return null;
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            result.append(shiftCharacter(c));
        }
        return result.toString();
    }
    
    private char shiftCharacter(char c) {
        if (CharacterUtils.isLatinUppercase(c)) {
            return (char) ('A' + (c - 'A' + SHIFT) % CharacterUtils.ALPHABET_SIZE);
        } else if (CharacterUtils.isLatinLowercase(c)) {
            return (char) ('a' + (c - 'a' + SHIFT) % CharacterUtils.ALPHABET_SIZE);
        }
        return c;
    }
    
    @Override
    public String getName() {
        return "ROT13";
    }
    
    @Override
    public String getDescription() {
        return "Nihutab iga tähte 13 positsiooni võrra. Sümmeetriline šiffer.";
    }
    
    @Override
    public String getExample() {
        return "'Hello' -> 'Uryyb'";
    }
}

