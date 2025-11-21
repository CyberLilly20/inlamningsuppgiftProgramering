📖 Beskrivning
===
Detta Java‑program består av **tre klasser**:

1. **TextReader**
    - Läser in text rad för rad från användaren.
    - Skriver ut resultatet när användaren skriver `stop`.

2. **TextCounter**
    - Logikklassen som räknar:
        - Antal rader (exklusive raden med `stop`)
        - Antal tecken
        - Antal ord
        - Det längsta ordet
    - Har metod för att kontrollera om användaren har skrivit `stop`.

3. **TestTextCounter**
    - En JUnit‑testklass med minst tre testfall som kontrollerar olika delar av logiken:
        - Att `stop` identifieras korrekt.
        - Att rader och tecken räknas rätt.
        - Att ord och längsta ord beräknas korrekt.




---


Introduktion till programmering
===


När man börjar med objektorienterad programmering eller kort OOP, dyker tre ord upp hela tiden som objekt, konstruktor och attribut. Men vad betyder de egentligen?

`Objekt`

När vi skapar en digital version av något från verkligheten som till exempel en bil, en person eller en frukt. Detta som vi skapar är ett objekt. Objekt är en konkret instans av en klass med sina egna egenskaper och funktioner. Exempel en bil me egenskaper som färgen (röd) och märket (Volvo) och funktioner som att starta och köra. Alla dessa saker är en del av objektet.



`Konstruktor`

Konstruktor är en metod som anropas när ett objekt är skapad.  Konstruktorn har ofta samma namn som klassen och kan ta parameter so att alla viktiga värden sätts från början.  Exempel när man skapar ett nytt objekt new Bil(“Volvo, röd”) anropas konstruktorn för att sätta märke och färg.



`Attribut`

Attribut är som objektens personliga egenskaper. Det laggar data som är specifik för varje objekt. Exempel för en person kan det vara namn, ålder och adress. För en bil kan det vara färg och märke. Varje objekt har sina egna värden för dessa attribut. Så även om det fins olika objekt dem kam ha olika egenskaper även om de tillhör samma klass.


### Versionshantering

Versionshantering är som ett smart sätt att spara och följa alla ändringar du gör i ett projekt. Systemet skapar en historik där varje ändring dokumenteras med meddelande vilket gör det enkelt att förstå projektets utveckling och återgå till tidigare versioner om något går fel.

Några viktiga delar:

`Commit:` Det sparas en uppdatering i projektet ofta med ett kort meddelande som förklarar vad har du gjort.


`Branching:` Det skapas en egen “gran” där du kan jobba på en ny funktion eller fixa en bugg utan att störa huvudprojektet.


`Merging:`När du är klar kan du slå ihop din gren med huvudgrenen så att alla får del av din kod.


`Samarbete:` Det är en central del av versionshantering. Flera personer kan jobba samtidigt och systemet hjälper till att hantera konflikter när samma fil ändras på olika sätt.


### TDD – Testdriven utveckling



TDD är en utvecklingsprocess där man skriver tester innan man skriver den faktiska koden.  En liten kontroll som säger vad koden ska göra innan man skriver själva funktionen.

`Red:`Du skriver ett test som du vet kommer misslyckas, eftersom funktionen inte finns än.


`Green:` Du skriver precis så mycket kod som behövs för att testet ska gå igenom.


`Refactor:` Du förbättrar koden att det seger ut snyggare och mer hållbart utan att ändra vad den gör.

Den här cykeln upprepas hela tiden och resultatet blir en kodbas som är vältestad, lätt att förstå och trygg att ändra i. TDD hjälper till att identifiera problemet tidigt, gör refaktorering säkrare eftersom testerna verifierar att ingen går sönder och funktionerar som levande dokumentation som visar hur koden är tänkt att användas.  