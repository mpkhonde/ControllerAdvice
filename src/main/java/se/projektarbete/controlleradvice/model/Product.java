package se.projektarbete.controlleradvice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

// Den här klassen representerar en produkt i databasen
@Entity
public class Product {

    // Primärnyckel, genereras automatiskt
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Namn på produkten, får inte vara tomt
    @NotBlank(message = "Namn får inte vara tomt")
    private String name;

    // Pris på produkten, måste vara större än 0
    @DecimalMin(value = "0.0", inclusive = false, message = "Pris måste vara större än 0")
    private BigDecimal price;

    // Fält som visar vem som skapade produkten
    @Column(name = "created_by")
    private String createdBy = "System";

    // Tom konstruktor som krävs av JPA
    public Product() {}

    // Konstruktor för att snabbt skapa en produkt med namn och pris
    public Product(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
        this.createdBy = "System";
    }

    // Getters och setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
