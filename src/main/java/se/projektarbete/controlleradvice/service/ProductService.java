package se.projektarbete.controlleradvice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import se.projektarbete.controlleradvice.exception.ProductNotFoundException;
import se.projektarbete.controlleradvice.model.Product;
import se.projektarbete.controlleradvice.repository.ProductRepository;
import se.projektarbete.controlleradvice.GDPR.GDPRUtil;
import java.util.List;

// Den här klassen innehåller logiken för att hämta, spara och ta bort produkter
@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    // Konstruktor som kopplar ihop serviceklassen med repositoryt
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Hämtar alla produkter
    public List<Product> getAllProducts() {
        log.info("Hämtar alla produkter från databasen");
        return productRepository.findAll();
    }

    // Hämtar en produkt via id
    public Product getProductById(Long id) {
        log.info("Försöker hämta produkt med id: {}", id);

        // Om produkten inte finns kastas ett undantag
        return productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Produkten med id {} hittades inte", id);
                    return new ProductNotFoundException("Produkten med id " + id + " hittades inte");
                });
    }

    // Sparar en ny produkt
    public Product saveProduct(Product product) {
        // Maskerar produktnamnet i loggen (GDPR)
        String maskedName = GDPRUtil.anonymizeProductName(product.getName());
        log.info("Sparar ny produkt (namn maskerat): {}", maskedName);

        // Sparar produkten i databasen
        return productRepository.save(product);
    }

    // Söker efter en produkt via namn
    public Product findByName(String name) {
        log.info("Söker efter produkt med namn (maskerat): {}", GDPRUtil.mask(name));

        return productRepository.findByName(name)
                .orElseThrow(() -> {
                    log.warn("Produkten med namn '{}' hittades inte", GDPRUtil.mask(name));
                    return new ProductNotFoundException("Produkten med namn '" + name + "' hittades inte");
                });
    }

    // Tar bort en produkt
    public void deleteProduct(Long id) {
        // Kollar först om produkten finns
        if (!productRepository.existsById(id)) {
            log.warn("Försökte ta bort produkt som inte finns, id: {}", id);
            throw new ProductNotFoundException("Produkten med id " + id + " finns inte");
        }

        // Tar bort produkten
        productRepository.deleteById(id);
        log.info("Produkten med id {} har tagits bort", id);
    }
}
