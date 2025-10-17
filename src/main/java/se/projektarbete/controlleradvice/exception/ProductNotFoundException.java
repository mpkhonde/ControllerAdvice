package se.projektarbete.controlleradvice.exception;

// Det här är en egen klass för felhantering
// Den används när en produkt inte hittas i databasen
public class ProductNotFoundException extends RuntimeException {

    // Konstruktor som tar emot ett meddelande
    // Meddelandet skickas vidare till RuntimeException
    public ProductNotFoundException(String message) {
        super(message);
    }
}
