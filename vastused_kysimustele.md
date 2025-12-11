# Vastused Java ja programmeerimise küsimustele

---

## Java ja OOP loogika

### 1. Java klasside loogika ja teooria

Java on objekt-orienteeritud programmeerimiskeel, kus kõik kood asub klassides. Klass on "mall", mille põhjal luuakse objekte.

**Põhilised komponendid:**
- **Klass** - definitsioon, mis kirjeldab andmeid (väljad) ja käitumist (meetodid)
- **Objekt** - klassi konkreetne eksemplar
- **Meetod** - funktsioon klassi sees, mis teostab mingit tegevust. Meetodit võivad sõltuvalt projekti ja konkreetse klassi olemusest teostada mistahes funktsionaalsust.
- **Konstruktor** - spetsiaalne meetod klassi mallist konkreetse objekti loomiseks

### 2. Miks tekivad .class failid?

`.java` fail sisaldab inimloetavat lähtekoodi, mille programmeerija kirjutab. Tegemist on põhimõtteliselt tekstifailiga, mis sisaldab koodi.

`.class` fail sisaldab **baitkoodi** (bytecode) - see on kompileeritud versioon, mida Java Virtual Machine (JVM) saab käivitada. Loe lisaks või küsi LLM-ilt JVM-i ja `bytecode` olemuse kohta, luban, et õpid palju Java kohta. Loe lisaks ka kompileerimise protsessi kohta üldiselt.

**Protsess:**
```
Lähtekood (.java) → Kompilaator (javac) → Baitkood (.class) → JVM → Käivitamine
```

`.class` fail on binaarne ja inimloetamatu, kuid platvormist sõltumatu - sama .class fail töötab Windowsis, Linuxis ja macOS-is (kui JVM on installitud).

### 3. Miks mõnel tekib eraldi CypherTool.class?

`.class` fail tekib **iga klassi kohta eraldi**, isegi kui mitu klassi on samas `.java` failis.

Kui failis on mitu klassi (nt `public class Main` ja `class CypherTool`), tekib igaühe jaoks eraldi `.class` fail.

### 4. Miks kasutada eraldi build-kausta?

**Põhjused:**
- Hoiab lähtekoodi ja kompileeritud failid eraldi
- Lihtsustab puhastamist (`rm -rf build/`)
- Versioonihalduses (gitignore) saab `build/` kausta ignoreerida

NB! Hea tava on kompileeritud (.class) faile mitte pushida remote reposse, vaid lisada need `.gitignore` faili.

**Kompileerimine build-kausta:**
```bash
javac -d build src/*.java
java -cp build Main
```

### 5. Java projekti struktuur tervikuna

**Lihtne projekt:**
```
projekt/
├── Main.java      # sisaldab main() meetodit - minimalistlik sisenemispunkt programmi, alati vajalik, kui ehitad jooksutatavat programmi.
├── Klass1.java    # abiklass
└── Klass2.java    # abiklass
```

Üldiselt ei ole projekti struktuurile tavaliselt kõikehõlmavaid nõudeid (v. a. Main.java fail, mis peab eksisteerima), vaid struktuur peaks loomulikul teel välja kujunema sõltuvalt projekti olemusest ja funktsionaalsusest.

Hiljem õppes hakkate kasutama ka raamistikke ja tööriistu nagu Maven, Gradle, Spring Boot, etc, mis annavad teatavad tavad ja reeglid ette ja lihtsustavad suuremate projektide haldamist. Aga nendest saate rohkem aimu juba põhiõppes.

### 6. getDescription() ja getExample() meetodid

**Kasutus:**
- `getDescription()` - tagastab šifri funktsionaalsuse kirjelduse
- `getExample()` - tagastab šifri näidise

Lisasin need, kuna minu programmil oli ka "Abi" funktsionaalsus, mis polnud ülesandes otseselt ette nähtud.

```java
public String getDescription() {
    return "See meetod krüpteerib teksti Caesar šifriga";
}

public String getExample() {
    return "encrypt('hello', 3) -> 'khoor'";
}
```

---

## Programmeerimise õppimise loogika

### 7. Koodi jagamine mitmeks failiks/klassiks

**Millal jagada:**
- Kui on selgelt eristatavad loogilised osad
- Kui sama koodi kasutatakse mitmes kohas
- Kui klass teeb selgelt rohkem kui ühte asja, mida oleks mõistlik lahutada.

**Reegel:** Üks klass = üks vastutus (Single Responsibility Principle)

### 8. VS Code vs kompileeritud Java failid

**VS Code (IDE kaudu):**
- Mugav arendamiseks ja debugimiseks
- Automaatne kompileerimine
- Hea algajatele

**Käsurealt kompileerimine:**
- Täielik kontroll protsessi üle
- Õpetab, kuidas Java tegelikult töötab
- Skriptidega automatiseeritav (nagu nt run.sh skript)

**Soovitus:** Õpi mõlemat - IDE mugavuse jaoks, käsurida mõistmise jaoks.

NB! Kompileerimine class failideks toimub tegelikult alati, VS-code lihtsalt peidab selle kasutaja eest.

### 9. AI-vahendid koodimise õppimiseks (TOP 3)

Igapäevases töös on hetkel koodimiseks minu arvates parimad Claude mudelid (Opus 4.5 ja Sonnet 4.5) ja ka chatGPT mudelid on head, kuid veidi aeglasemad. 

Õppimise seisukohalt on tähtis neid tööriistu kasutada õigesti.

**NB!** AI on abivahend, mitte asendus õppimisele. Alati proovi alguses ise probleem ära lahendada ja alles siis küsi AI käest, kas kuidagi saaks paremini või lihtsamalt.

---

## Versioonihaldus, failid ja tööriistad

### 10. run.sh faili ülesehitus

`run.sh` on **shell-skript**, mis automatiseerib käske.

**Tüüpiline struktuur:**
```bash
#!/bin/bash

# Kompileeri
javac -d build src/*.java

# Käivita testid
java -cp build:lib/junit.jar org.junit.runner.JUnitCore TestClass

# Või käivita programm
java -cp build Main
```

**Seosed testimisega:**
- run.sh otselt teste ei jooksuta, selle abil on lihtsalt mugav programmi käivitada
- testimise jaoks on võimalik teha samasugune mugavusscript (test.sh)
- .sh scriptide abil on võimalik paljusid protsesse automatiseerida ja kiirendada nii oma tööd.

### 11. Mis on "repo"?

**Repo = Repository**

See on versioonihalduse (Git) andmebaas, mis salvestab kogu projekti ajaloo.

**Kuhu luua:**
- **Lokaalselt:** `git init` projekti kaustas
- **Kaughoidlas (Remote repository):** GitHub, Gitea

**Mida silmas pidada:**
- Ära lisa salasõnu ega API võtmeid repo'is
- Kasuta `.gitignore` faili, et hoida ebavajalikud failid (andmed, genereeritud väljundid, vahemälu) repositooriumist väljas. Java puhul nt .class faile ei tohiks reposse pushida.
- Tee regulaarseid pigem lühikesi commit'e
- Kirjuta selgeid commit-sõnumeid

### 12. Korralik README.md

**Struktuur:**
```markdown
# Projekti nimi

Lühike kirjeldus, mida projekt teeb.

## Paigaldamine
```bash
git clone ...
cd projekt
```

## Kasutamine
```bash
java Main
```

## Näited
Kuidas programmi kasutada...

## Autorid
- Nimi
```

**Miks vajalik:**
- Esmamulje projektist
- Juhised teistele (ja tulevikus endale)
- Professionaalsuse näitaja

### 13. .gitignore kasutamine

**Jah, kindlasti soovitatav!**

**Mida lisada:**
```gitignore
# Kompileeritud failid
*.class
build/
out/

# Sõltuvused
node_modules/ (NB! Väga tähtis ka teile tulvikus seoses javascriptiga)

# Keskkonnamuutujad
.env
```

**Millal:** Loo `.gitignore` kohe projekti alguses, enne esimest commit'i.

---

## Meeskonnatöö

### 14. Ülesannete jagamine tiimis

**Hea loogika:**
1. **Jaga funktsionaalsuse järgi** - igaüks vastutab kindla osa eest
2. **Määra selged piirid** - kes teeb mida
3. **Code review** - vaadake üksteise koodi üle

**Töövoo osad:** git branching, pull requestid, code review.

---

## Testid ja skriptid

### 15. Testide kirjutamine praktikas

**Testid on tavaliselt eraldi failides:**
```
projekt/
├── src/
│   └── Calculator.java
└── test/
    └── CalculatorTest.java
```

**JUnit näide:**
```java
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {
    @Test
    public void testAdd() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
    }
}
```

**Praktikas:** Suuremates projektides alati eraldi `test/` kaustas

---

## Muu

### 16. Õppimiskõver ja "liiga hilja"

**Pole kunagi liiga hilja!** Programmeerimine on oskus, mida saab õppida igas vanuses.

**Realistlik õppimiskõver:**
- **1-3 kuud:** Baassüntaks, lihtsad programmid, palju segadust - see on täiesti normaalne
- **3-6 kuud:** Hakkad üldisest programmeerimise loogikast aru saama, suudad iseseisvalt väiksemaid (veebi)projekte teha
- **6 kuud - 1 aasta:** Spetsiifiliste oskuste kasvatamine ja raamistikega harjumine (nt React, Tailwind, Spring Boot, etc.)

**Oluline:** Segadus on õppimise osa. Kui kõik tundub lihtne, ei õpi sa midagi uut.

---

## Isiklikud küsimused

### Milline üks lause või põhimõte aitab algajal kõige paremini programmeerimise loogikast aru saada?

Jaga ette antud probleem lihtamateks väiesteks osadeks ja lahenda need üksteise järel.

### Kas Kevin plaanib oma CypherTooli ka kuhugi reposse avalikult üles panna?

Repo link: https://github.com/Whovillage/cypher

### Kevin — kas lõpetasid arstiteaduse enne programmeerimisse tulekut?

Jah ning töötasin ka 2 aastat üldarstina.

### Miks kasutad macOS-is bash'i, kuigi vaikimisi shell on zsh?

Lihtsalt harjumusest, igapäevatöös kasutame palju ka Linuxit.
