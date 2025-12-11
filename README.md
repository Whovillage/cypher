# Krüpteerimistööriist

Konsoolipõhine Java rakendus teksti krüpteerimiseks ja dekrüpteerimiseks klassikaliste šifritega.

## Toetatud šifrid

| Šiffer | Kirjeldus |
|--------|-----------|
| **ROT13** | Nihutab iga tähte 13 positsiooni. Sümmeetriline (krüpteerimine = dekrüpteerimine). |
| **Atbash** | Asendab iga tähe vastupidise tähega (A↔Z, B↔Y). Sümmeetriline. |
| **Caesar** | Nihutab tähti määratud arvu positsiooni võrra (vaikimisi 5). |

Eesti täpitähed (ä, ö, ü, õ), numbrid ja kirjavahemärgid jäävad muutmata.

## Kompileerimine ja käivitamine

```bash
./run.sh
```

Või manuaalselt:

```bash
# Kompileeri
javac -encoding UTF-8 -d out src/ee/cypher/util/*.java src/ee/cypher/cipher/*.java src/ee/cypher/ui/*.java src/ee/cypher/*.java

# Käivita
java -cp out ee.cypher.Main
```

## Testide käivitamine

Testid kasutavad JUnit 5 raamistikku. Lae alla [junit-platform-console-standalone](https://mvnrepository.com/artifact/org.junit.platform/junit-platform-console-standalone) JAR fail.

```bash
./test.sh
```

Või manuaalselt:

```bash
# Kompileeri testid
javac -encoding UTF-8 -cp "out:junit-platform-console-standalone.jar" -d out test/ee/cypher/cipher/*.java

# Käivita testid
java -jar junit-platform-console-standalone.jar --class-path out --scan-class-path
```

## Projekti struktuur

```
├── src/ee/cypher/
│   ├── Main.java              # Sisenemispunkt
│   ├── cipher/
│   │   ├── Cipher.java        # Šifri liides
│   │   ├── Rot13Cipher.java   # ROT13 implementatsioon
│   │   ├── AtbashCipher.java  # Atbash implementatsioon
│   │   └── CaesarCipher.java  # Caesar implementatsioon
│   ├── ui/
│   │   └── ConsoleUI.java     # Kasutajaliides
│   └── util/
│       └── CharacterUtils.java # Abimeetodid
└── test/ee/cypher/cipher/
    └── Rot13CipherTest.java   # ROT13 ühiktestid
```

## Kasutamine

```
────────────────────────────────────────
  KRÜPTEERIMISTÖÖRIIST
────────────────────────────────────────

Vali tegevus:
  1. Krüpteeri
  2. Dekrüpteeri
  3. Abi

Sinu valik: 1

Vali krüpteerimismeetod:
  1. ROT13
  2. Atbash
  3. Caesar (nihe 5)

Sinu valik: 1

Sisesta sõnum: Hello World

────────────────────────────────────────
Krüpteeritud (ROT13):
Uryyb Jbeyq
────────────────────────────────────────
```

## Uue šifri lisamine

1. Loo uus klass, mis implementeerib `Cipher` liidest
2. Lisa see `Main.java` failis `ciphers` listi

```java
public class MyNewCipher implements Cipher {
    @Override
    public String encrypt(String text) { /* ... */ }
    
    @Override
    public String decrypt(String text) { /* ... */ }
    
    @Override
    public String getName() { return "Uus šiffer"; }
    
    @Override
    public String getDescription() { return "Kirjeldus"; }
    
    @Override
    public String getExample() { return "'abc' -> 'xyz'"; }
}
```

## Autorid

Kevin Kesküla

