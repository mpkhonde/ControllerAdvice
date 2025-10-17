package se.projektarbete.controlleradvice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.projektarbete.controlleradvice.model.Product;
import java.util.Optional;

// Repository används för att prata med databasen
// Här använder vi Spring Data JPA som sköter det mesta automatiskt
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Egen metod för att söka efter en produkt via namn
    // Optional används för att hantera om produkten inte finns
    Optional<Product> findByName(String name);
}
