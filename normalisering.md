# Labboration 2 - Del 2

## Steg 1 - Dela upp kunduppgifterna

| Uthyrningsnummer | Datum      | Kundnamn  | E-post           | Telefon     | Filmtitel   | Speltid (min) |
|------------------|------------|-----------|------------------|-------------|-------------|--------------:|
| 101              | 2026-11-01 | Anna Berg | anna@example.com | 070-1111111 | Stjärnresan |           119 |
| 102              | 2026-11-02 | Erik Lind | erik@example.com | 070-2222222 | Månjakten   |            99 |
| 103              | 2026-11-05 | Anna Berg | anna@example.com | 070-1111111 | Månjakten   |            99 |

Jag delade upp kunduppgifterna i tre kolumner. epost, telefonnummer och kundnummer. Nu kan jag läsa eller ändra
telefonnumret i en egen cell. Annas telefonummer står fortfarande på två rader eftersom hon har hyrt två gånger.

## Steg 2 - Hitta upprepande uppgifter.

Annas kunduppgifter finns på rad 101 och 103. Om hon byter telefonnummer måste båda raderna ändras. Annars kan Anna få
två olika telefonnummer i registret. månjakten och dess speltid på 99 min fiss på rad 102 och 103. Om speltiden behöver
rättas så måste båda raderna ändras.

## Steg 3 - Dela upp uppgifterna i tre tabeller:

### Kund

| E-post           | Kundnamn  | Telefon     |
|------------------|-----------|-------------|
| anna@example.com | Anna Berg | 070-1111111 |
| erik@example.com | Erik Lind | 070-2222222 |

### Film

| Filmtitel   | Speltid (min) |
|-------------|--------------:|
| Stjärnresan |           119 |
| Månjakten   |            99 |

### Uthyrning

| Uthyrningsnummer | Datum      | Kundens e-post   | Filmtitel  |
|------------------|------------|------------------|------------|
| 101              | 2026-11-01 | anna@example.com | Sjärnresan | 
| 102              | 2026-11-02 | erik@example.com | Månjakten  |
| 103              | 2026-11-05 | anna@example.com | Månjakten  |

Nu sparas Annas telefonnummer en gång i Kund och Månjaktens speltid en gång i Film. I uthyrning använder jag
e-postadressen och filmtiteln för att hitta rätt kund och film.

## Steg 4 - Välj nycklar och beskriv relationerna

| Tabell    | Primärnyckel (PK) | Främmande nyckel (FK)        |
|-----------|-------------------|------------------------------|
| Kund      | E-post            |                              |
| Film      | Filmtitel         |                              |
| Uthyrning | Uthyrningsnummer  | Kundens e-post → Kund.E-post |
| Uthyrning |                   | Filmtitel → Film.Filmtitel   |

E-post identifierar kunden och filmtiteln identifierar filmen enligt uppgiften. Uthyrningsnumret identifierar varje
uthyrning.

En kund kan ha flera uthyrningar och en film kan förekomma i flera uthyrningar. Båda relationerna är en-till-många.
Varje uthyrning pekar på exakt en kund och en film.

Jag kan återskapa uppgifterna för uthyrning 103 genom att följa e-postadressen till Anna Berg och filmtiteln till
Månjakten. Då får jag tillbaka Annas telefonnummer och filmens speltid på 99 minuter.
