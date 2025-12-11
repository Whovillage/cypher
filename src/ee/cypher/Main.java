package ee.cypher;

import ee.cypher.cipher.AtbashCipher;
import ee.cypher.cipher.CaesarCipher;
import ee.cypher.cipher.Cipher;
import ee.cypher.cipher.Rot13Cipher;
import ee.cypher.ui.ConsoleUI;
import java.util.List;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        List<Cipher> ciphers = List.of(
            new Rot13Cipher(),
            new AtbashCipher(),
            new CaesarCipher()
        );
        
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleUI ui = new ConsoleUI(scanner, ciphers);
            ui.run();
        }
    }
}

