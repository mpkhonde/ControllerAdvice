package se.projektarbete.controlleradvice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.projektarbete.controlleradvice.model.Product;
import se.projektarbete.controlleradvice.service.ProductService;
import se.projektarbete.controlleradvice.exception.ProductNotFoundException;
import java.util.List;

// Den här klassen tar emot alla anrop som har med produkter att göra
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    // Konstruktor som kopplar controllern till serviceklassen
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Hämtar alla produkter
    @GetMapping
    public List<Product> getAllProducts() {
        // Hämtar en lista med alla produkter från databasen
        return productService.getAllProducts();
    }

    // Hämtar en produkt med hjälp av id
    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        try {
            // Försöker hämta produkten med det id som skickas in
            Product product = productService.getProductById(id);
            return ResponseEntity.ok(product);
        } catch (ProductNotFoundException e) {
            // Om produkten inte finns skickas 404 som svar
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Produkten med ID " + id + " hittades inte.");
        }
    }

    // Lägger till en ny produkt
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        // Sparar produkten i databasen
        Product savedProduct = productService.saveProduct(product);
        // Returnerar status 201 Created om allt gick bra
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    // Tar bort en produkt med hjälp av id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        try {
            // Försöker ta bort produkten
            productService.deleteProduct(id);
            return ResponseEntity.ok("Produkten raderades.");
        } catch (ProductNotFoundException e) {
            // Om produkten inte hittas skickas 404
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Produkten hittades inte.");
        } catch (Exception e) {
            // Om något annat fel inträffar
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ett fel uppstod vid radering.");
        }
    }
}
