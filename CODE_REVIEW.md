# CypherTool Koodiülevaade

**Ülevaate kuupäev:** 9. detsember 2025  
**Ülevaataja:** Kevin Kesküla ja Claude Opus 4.5
**Ülevaadatav fail:** `CypherTool.java`

---

## Kokkuvõte

Project CypherTool implementeerib krüpteerimise ja dekrüpteerimise funktsionaalsuse kasutades ROT13, Atbash ja Caesar šifreid. Šifri algoritmid on korrektselt implementeeritud, kuid on mitmeid kohti, mida annaks parandada nii koodi kvaliteedi, projekti struktuuri kui ka kasutajakogemuse osas.

## 1. Koodi kvaliteet

### 1.1 Suuremad probleemid

#### 1.1.1 `package` nimetamise konventsioon Java programmeerimiskeeles

```java
package Grupitöö;
```

**Probleem:** Java `package` nimed peaksid kasutama ainult väiketähti ASCII tähestikust. Suurtähtede ja täpitähtede kasutamine rikub Java head tava ja võib põhjustada platvormidevahelisi ühilduvusprobleeme.

**Soovitus:**
```java
package groupwork;
// või
package ee.cypher.tool;
```

#### 1.1.2 Ressursside leke - Scanner ei ole suletud

```java
Scanner sc = new Scanner(System.in);
```

**Probleem:** Scannerit ei suleta, põhjustades ressursside leket. `System.in` puhul ei ole see tegelikult kriitiline, kuid see on üldiselt halb praktika, mis võib põhjustada probleeme näiteks programmide puhul, mis tegelevad failide lugemisega (mäluleke, faililukud jne)

**Soovitus:** Kasuta try-with-resources:
```java
try (Scanner sc = new Scanner(System.in)) {
    // põhitsükkel siin
}
```

#### 1.1.3 Puuduv switch default juhtum

**Probleem:** Switch lauses puudub `default`. hea tava eeldab, et `default` oleks käsitletud, et välistada programmi ootamatu käitumine.

**Soovitus:**
```java
switch (valik3) {
    case 1:
        tulemus = processRot13(text);
        break;
    case 2:
        tulemus = processAtbash(text);
        break;
    case 3:
        tulemus = processCaesar(text, nihe, krüpteeri);
        break;
    default:
        System.out.println("Tundmatu valik!");
        continue;
}
```

### 1.2 Keskmise tõsidusega probleemid

#### 1.2.1 Eesti keele kasutus

**Probleem:** Muutujate ja meetodite nimed segavad eesti keelt (`valik1`, `nihe`, `krüpteeri`, `tulemus`) inglise keelega (`text`, `result`, `input`). See vähendab koodi loetavust ja hooldatavust.

**Soovitus:** Defineeri muutujad inglise keeles, see on eelistatud rahvusvaheliseks koostööks.

#### 1.2.2 Maagilised numbrid

```java
int nihe = 5;
```

**Probleem:** Caesar šifri nihke väärtus on "hard coded". Maagilised numbrid vähendavad koodi hooldatavust ja selgust.

**Soovitus:** Defineeri konstantidena:
```java
private static final int CAESAR_SHIFT = 5;
private static final int ROT13_SHIFT = 13;
private static final int ALPHABET_SIZE = 26;
```

#### 1.2.3 Järjepidevus stringide võrdlemisel

**Probleem:** Numbrilised valikud kasutavad `equals()` meetodit, samas kui "exit" kasutab `equalsIgnoreCase()`. See ebajärjekindlus võib tekitada segadust.

**Soovitus:** Ole järjekindel. Kui soovitakse tõstutundlikkust ignoreerida, rakenda seda ühtlaselt.

### 1.3 Väiksemad probleemid

#### 1.3.1 Tähtede kontrolli loogika dubleerimine

**Probleem:** Sarnane tähtede vahemiku kontrollimise loogika on dupleeritud šifrimeetodites.

**Soovitus:** Eralda tähtede klassifitseerimine:
```java
private static boolean isLatinUppercase(char c) {
    return c >= 'A' && c <= 'Z';
}

private static boolean isLatinLowercase(char c) {
    return c >= 'a' && c <= 'z';
}
```

## 2. Projekti struktuur

### 2.1 Ühefailine arhitektuur
**Tõsidus:** Keskmine

**Probleem:** Kogu loogika asub ühes failis (200+ rida). See muudab koodi hooldamise, testimise ja laiendamise raskemaks.

**Soovitus:** Eralda mitmeks klassiks ("separation of concerns"):

```
src/
├── ee/cypher/
│   ├── Main.java                 // Sisenemispunkt
│   ├── ui/
│   │   └── ConsoleUI.java        // Kasutaja suhtlus
│   ├── cipher/
│   │   ├── Cipher.java           // Liides
│   │   ├── Rot13Cipher.java
│   │   ├── AtbashCipher.java
│   │   └── CaesarCipher.java
│   └── util/
│       └── InputValidator.java
```

### 2.2 Vastutusalade eraldamise puudumine
**Tõsidus:** Keskmine

**Probleem:** `main` meetod tegeleb:
- Kasutaja sisendi/väljundiga
- Sisendi valideerimisega
- Menüü navigeerimisega
- Šifri valikuga
- Tulemuse kuvamisega

**Soovitus:** Eralda eri funktsioonid eri klassidesse:
- **Model:** Šifri algoritmid
- **View:** Konsooli väljundi vormindamine
- **Controller:** Menüü navigeerimine, sisendi käsitlemine

### 2.3 Puuduv liides/abstraktsioon
**Tõsidus:** Madal

**Probleem:** Uue šifri lisamine nõuab switch lause muutmist ja uue meetodi lisamist. Ühist liidest ei eksisteeri.

**Soovitus:** Defineeri šifri liides:
```java
public interface Cipher {
    String encrypt(String text);
    String decrypt(String text);
    String getName();
}
```

## 3. Kasutajakogemus

### 3.1 Kriitilised probleemid

#### 3.1.1 `README.md` puudumine

**Probleem:** Puudub `README.md` fail, mis sisaldab projekti ülevaadet, installimist ja kasutamise juhiseid.

**Soovitus:** Lisa `README.md` fail, mis sisaldab projekti ülevaadet ja kasutamise juhiseid.

### 3.3 Väiksemad probleemid

#### 3.3.1 Piiratud šifri informatsioon

**Probleem:** Menüüvalik "3. Ceasar (nihe 5)" kirjutab "Caesar" valesti ja ei selgita, mida nihe 5 tähendab tundmatutele kasutajatele.

**Soovitus:**
```java
System.out.println("3. Caesar šiffer (nihutab tähestikku 5 positsiooni)");
```

#### 3.3.2 Ekraani tühjendamise puudumine toimingute vahel

**Probleem:** Mitu toimingut tekitavad segase konsooli väljundi.

**Soovitus:** Lisa visuaalsed eraldajad või tühjenda ekraan (platvormist sõltuv).

## 4. Positiivsed aspektid

- ✅ Põhilised šifri algoritmid on korrektselt implementeeritud
- ✅ Hea eesti eritähtede käsitlemine (säilitatakse, mitte ei rikuta)
- ✅ Sisendi valideerimine takistab vigaseid menüüvalikuid
- ✅ Väljumisvalik on saadaval mitmest kohast
- ✅ Tsükli struktuur võimaldab mitut toimingut ilma taaskäivitamiseta
- ✅ Tühja sisendi valideerimine takistab vigu
- ✅ Selge šifriloogika eraldamine individuaalseteks meetoditeks


