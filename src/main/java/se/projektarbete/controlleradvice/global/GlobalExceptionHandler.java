package se.projektarbete.controlleradvice.global;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import se.projektarbete.controlleradvice.exception.ProductNotFoundException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

// Den här klassen fångar upp alla fel som händer i hela projektet
// På så sätt slipper man skriva try och catch överallt
@ControllerAdvice
public class GlobalExceptionHandler {

    // Logger används för att skriva ut information och fel i konsolen
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Hanterar felet när en produkt inte hittas
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleProductNotFound(ProductNotFoundException ex) {
        // Skriver ut en varning i loggen
        logger.warn("Fel: {}", ex.getMessage());

        // Skapar ett map-objekt med information om felet
        Map<String, Object> error = new HashMap<>();

        // Tidpunkt när felet uppstod
        error.put("timestamp", LocalDateTime.now());

        // Statuskod 404
        error.put("status", HttpStatus.NOT_FOUND.value());

        // Kort beskrivning av felet
        error.put("error", "Produkt hittades inte");

        // Meddelandet från exception
        error.put("message", ex.getMessage());

        // Returnerar ett svar med felet och status 404
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // Fångar upp alla andra fel som inte har en egen handler
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericError(Exception ex) {
        // Skriver ut felet i loggen
        logger.error("Ett oväntat fel uppstod: {}", ex.getMessage());

        // Skapar ett map-objekt med information om felet
        Map<String, Object> error = new HashMap<>();
        // När felet hände
        error.put("timestamp", LocalDateTime.now());
        // Statuskod 500
        error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        error.put("error", "Internt serverfel");
        // Själva felmeddelandet
        error.put("message", ex.getMessage());

        // Returnerar svaret med status 500 (internt serverfel)
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
