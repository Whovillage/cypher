package ee.cypher.cipher;

import ee.cypher.util.CharacterUtils;

public class AtbashCipher implements Cipher {
    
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
            result.append(reverseCharacter(c));
        }
        return result.toString();
    }
    
    private char reverseCharacter(char c) {
        if (CharacterUtils.isLatinUppercase(c)) {
            return (char) ('Z' - (c - 'A'));
        } else if (CharacterUtils.isLatinLowercase(c)) {
            return (char) ('z' - (c - 'a'));
        }
        return c;
    }
    
    @Override
    public String getName() {
        return "Atbash";
    }
    
    @Override
    public String getDescription() {
        return "Asendab iga tähe vastupidise tähega (A↔Z, B↔Y jne). Sümmeetriline šiffer.";
    }
    
    @Override
    public String getExample() {
        return "'Hello' -> 'Svool'";
    }
}

