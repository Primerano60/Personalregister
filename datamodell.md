# Datamodell för personalregistret

## 1. Entiteter

Systemet håller reda på anställda, avdelningar och passerkort.

## 2. Attribut

- **Anställd** förnamn, efternamn, unik e-postadress och anställningsdatum.
- **Avdelning** namn och kontorstyp.
- **Passerkort** unikt kortnummer, utfärdande datum och sista giltighetsdatum.

## 3. Relationer

- Varje anställd tillhör exakt en avdelning. en avdelning kan ha en, noll eller flera anställda.
- Varje passerkort tillhör exakt en anställd. En anställd kan ha noll eller ett passerkort.

## 4. Primärnycklar

Tabelleran Anställd, Avdelning och passerkort har var sin kolumn som heter ID. Den är tabellens primärnyckel. Jag tog id
för att varje rad får ett unikt nummer. Då går det att skilja på två anställda även om de har samma namn.

## 5. Främmande nycklar

I tabellen Anställd pekar avdelnings id på id i tabellen avdelning. Den visa vilken avdelning den anställda tillhör I
tabellen Passer kort pekar anställd_id på id i tabellen anställd. Den visar vem kortet tillhör.

## 6. Kardinalitet

- Avdelning-Anställd: En avdelning kan ha noll, en eller flera anställda. Varje anställd måste tillhöra exakt en
  avdelning.
- Anställd-Passerkort: En anställd kan ha noll eller ett passerkort. Varje passerkort måste tillhöra exakt en anställd.

## 7. Datatyper och regler

- Avdelning id är en Int. Namn och kontorsort är en VARCHAR.
- Anställd: id och avdelnings_id är INT. Förnamn och efternamn och E-post är VARCHAR. anställningsdatum är DATE.
- Passerkort id och anställdnings id är INT. kortnummer är VARCHAR för att det sparas exakt som det står.
  utfärdningsdatum och sista gilltighetsdatum är DATE.

Alla kolumner är obligatoriska (NOT NULL)
E-post och kortnummer är (UNIQUE). Anställnings id också unikt i passerkort så att samma anställd bara kan få ett kort.

Jag valde INT för ID:n VARCHAR för text och DATE för datum. Kortnummret sparas som text för att kunna behålla indelade
nollor

## Java-modellen

Klasserna Anstalld, Avdelning och Passerkort motsvarar tabellerna anstalld, avdelning och passerkort.

I databasen kopplas en anställd till sin avdelning med avdelnings_id. I Java har Anstalld ett fält av typen Passerkort.
Om fältet är null saknar den anställda passerkort.

I Main.Java visar jag båda fallen. Anna har ett passerkort men inte Erik.

## G1 - Anställda med avdelning

![img_1.png](img_1.png)

INNER JOIN matchar den anställdas avdelnings_id me avdelningens id. Resultatet visar att Anna och Erik jobbar på IT och
Sara jobbar på HR:

## G2 - Avdelningar med anställda

![img_2.png](img_2.png)

LEFT JOIN visar alla avdelningar. Ekonomi visar med NULL för och efternamn eftersom ingen anställd är kopplad till den
avdelningen.

## Java program utskrift

![img_3.png](img_3.png)

## Så startar programmet

Öppnar Main.java i intellij och klicka på den gröna triangeln brevid main. Utskriften visar i fliken Run längst ner.

## Färdig datamodell

![img_4.png](img_4.png)