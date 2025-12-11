package ee.cypher.ui;

import ee.cypher.cipher.Cipher;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    
    private static final String SEPARATOR = "────────────────────────────────────────";
    private static final String EXIT_COMMAND = "exit";
    
    private final Scanner scanner;
    private final List<Cipher> ciphers;
    
    public ConsoleUI(Scanner scanner, List<Cipher> ciphers) {
        this.scanner = scanner;
        this.ciphers = ciphers;
    }
    
    public void run() {
        printWelcome();
        
        while (true) {
            String operation = selectOperation();
            if (operation == null) break;
            
            Cipher cipher = selectCipher();
            if (cipher == null) break;
            
            String text = getText();
            if (text == null) break;
            
            String result = operation.equals("1") 
                ? cipher.encrypt(text) 
                : cipher.decrypt(text);
            
            printResult(result, cipher, operation.equals("1"));
        }
        
        printGoodbye();
    }
    
    private void printWelcome() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  KRÜPTEERIMISTÖÖRIIST");
        System.out.println(SEPARATOR);
        System.out.println("Tere tulemast! Sisesta 'exit' igal hetkel väljumiseks.\n");
    }
    
    private void printGoodbye() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("Head aega!");
        System.out.println(SEPARATOR + "\n");
    }
    
    private String selectOperation() {
        System.out.println("\nVali tegevus:");
        System.out.println("  1. Krüpteeri");
        System.out.println("  2. Dekrüpteeri");
        System.out.println("  3. Abi");
        
        while (true) {
            System.out.print("\nSinu valik: ");
            String input = scanner.nextLine().trim();
            
            if (input.equals(EXIT_COMMAND)) {
                return null;
            }
            
            if (input.equals("3")) {
                printHelp();
                continue;
            }
            
            if (input.equals("1") || input.equals("2")) {
                return input;
            }
            
            System.out.println("Vale valik! Palun sisesta 1, 2, 3 või 'exit'.");
        }
    }
    
    private void printHelp() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("  ABI");
        System.out.println(SEPARATOR);
        System.out.println("\nSaadaolevad šifrid:\n");
        
        for (int i = 0; i < ciphers.size(); i++) {
            Cipher c = ciphers.get(i);
            System.out.println((i + 1) + ". " + c.getName());
            System.out.println("   " + c.getDescription());
            System.out.println("   Näide: " + c.getExample());
            System.out.println();
        }
        
        System.out.println("Märkus: Eesti täpitähed (ä, ö, ü, õ) jäävad muutmata.");
        System.out.println(SEPARATOR);
    }
    
    private Cipher selectCipher() {
        System.out.println("\nVali krüpteerimismeetod:");
        
        for (int i = 0; i < ciphers.size(); i++) {
            Cipher c = ciphers.get(i);
            System.out.println("  " + (i + 1) + ". " + c.getName());
        }
        
        while (true) {
            System.out.print("\nSinu valik: ");
            String input = scanner.nextLine().trim();
            
            if (input.equals(EXIT_COMMAND)) {
                return null;
            }
            
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= ciphers.size()) {
                    return ciphers.get(choice - 1);
                }
            } catch (NumberFormatException ignored) {}
            
            System.out.println("Vale valik! Palun sisesta number 1-" + ciphers.size() + " või 'exit'.");
        }
    }
    
    private String getText() {
        System.out.print("\nSisesta sõnum: ");
        String input = scanner.nextLine();
        
        if (input.trim().equals(EXIT_COMMAND)) {
            return null;
        }
        
        if (input.trim().isEmpty()) {
            System.out.println("Sõnum ei saa olla tühi.");
            return getText();
        }
        
        return input;
    }
    
    private void printResult(String result, Cipher cipher, boolean encrypted) {
        String action = encrypted ? "Krüpteeritud" : "Dekrüpteeritud";
        System.out.println("\n" + SEPARATOR);
        System.out.println(action + " (" + cipher.getName() + "):");
        System.out.println(result);
        System.out.println(SEPARATOR);
    }
}

