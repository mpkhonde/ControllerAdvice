# ControllerAdvice

Det här är ett enkelt skolprojekt som visar hur man kan skapa ett API i Spring Boot.  
Programmet hanterar produkter som sparas i en databas med PostgreSQL.

## Syfte
Syftet är att visa hur man kan
- hämta, spara och ta bort produkter
- hantera fel på ett bra sätt
- spara data i en databas med JPA
- logga information på ett säkert sätt

## Hur man kör programmet
1. Starta PostgreSQL på datorn.
2. Skapa en databas som heter controlleradvice.
3. Öppna projektet i IntelliJ.
4. Kontrollera användarnamn och lösenord i application.properties.
5. Starta programmet genom att köra ControllerAdviceApplication.
6. Testa med Postman eller webbläsare:
    - GET http://localhost:8080/products
    - GET http://localhost:8080/products/1
    - POST http://localhost:8080/products
    - DELETE http://localhost:8080/products/1

## Databas
Tabellen product skapas automatiskt när programmet startar.  
Testdata finns i filen data.sql som lägger in fem produkter.

## Klasser i projektet
- ProductController: Tar emot anrop och skickar svar.
- ProductService: Logiken för att hämta och spara produkter.
- ProductRepository: Pratar med databasen.
- Product: Klassen för själva produkten.
- ProductDTO: Används för att skicka data till klienten.
- ProductNotFoundException: Felmeddelande när produkt saknas.
- GlobalExceptionHandler: Fångar fel i hela projektet.
- GDPRUtil: Maskerar känslig information i loggar.

## Verktyg
Java 17  
Spring Boot  
Spring Data JPA  
PostgreSQL  
Postman

## Sammanfattning
Projektet visar hur man bygger ett enkelt API med Spring Boot.  
Det går att hämta, spara och ta bort produkter på ett tydligt och säkert sätt.
