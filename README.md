---
author: Lektion 2
date: MMMM dd, YYYY
paging: "%d / %d"
---

# Lektion 2

```java
System.out.println("Godmorgon!");
```

## Agenda

1. Frågor och repetition
2. Fortsättning objekt-orienterad design
3. Övning med handledning

---


# Fråga

Fråga om den individuella uppgiften: "I en kommande kurs så kommer samma uppgift att användas för att spara all data till en databas. Det är rekommenderat att förbereda koden för att det skall implementeras." Vad menas med att förbereda koden? På vilket sätt gör man det?

# Svar

Vi kan förbereda för det genom att designa koden med OOP, speciellt inheritance och polymorphism som vi kommer att gå igenom idag. Vi kan designa koden så att den är enkel att bygga på och ändra.

Inheritance och polymorphism gör koden väldigt flexibel och enkel att modifiera, vilket gör det enkelt att koppla på en databas senare exempelvis.

---

# Fråga

Hur identifierar man abstrakt? Det är mycket lättare att identifiera Encapsulation, det är bara att kolla om variabeln är private eller inte. Men däremot abstrakt är lite svårare att identifiera tycker jag.

# Svar

Det kan vara svårt. Abstraction handlar om att dölja komplexitet och visa det väsentliga, men det finns inget specifikt att leta efter. Vissa nyckelord kan hjälpa: `abstract`, `interface`.

Det kan hjälpa att tänka, om man exempelvis ser en funktion: "Är det fler steg, kanske komplicerade steg, som måste göras i denna funktionen?". Om svaret är ja är funktionen en form av abstraction.

```java
// Abstraction
car.start();
database.save();

// Är detta abstraction?
System.out.println("Hello World!");
```

---

# Fråga

Ibland kan det vara svårt att börja på något projekt. Jag brukar ha många ideer men vet inte hur eller vart jag ska börja. Har du tips på en sådan situation?

# Svar

Tips:
- Leta upp liknande projekt och se hur de gör där
- Använd design-mönster (e.g. command-service-repository)
- Välj något av slump och skriv en funktion för det
   - Behöver du spara till fil? Skapa en `saveToFile` metod
- Planera ut alla funktioner i förväg, på papper

---

# 1. Abstraction

- Gör kod enkel att använda
- Generaliserar kod för flexibilitet
- Förenkla kod genom att “gömma” detaljer
- Förenkla kod genom att skapa ett enkelt API

---

# 2. Encapsulation

- Ett sätt att uppnå abstraction, den första pelaren
- Abstrahera kod genom att “gömma” data
- Låt objekt ansvara för sig själva genom att “gömma” data
- Förenkla kod genom att endast presentera API kod

---

# 3. Inheritance

- Återanvänd kod genom att ärva klasser
- Skapa ett enhetligt API genom arv
- Ärv metoder och fält
- Bildar ett slags hierarki med klasser

---

# 4. Polymorphism

- Bygger på inheritance, den tredje pelaren
- Ärv metoder och styr sedan implementationen
- Ökar kodens flexibilitet
