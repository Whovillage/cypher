package ee.cypher.cipher;

public interface Cipher {
    String encrypt(String text);
    String decrypt(String text);
    String getName();
    String getDescription();
    String getExample();
}

