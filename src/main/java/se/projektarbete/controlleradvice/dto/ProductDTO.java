package se.projektarbete.controlleradvice.dto;

import java.math.BigDecimal;

// DTO står för Data Transfer Object
// Den används för att skicka produktdata mellan backend och frontend
// utan att ta med allt från själva Product klassen
public class ProductDTO {

    // Id för produkten
    private Long id;

    // Namn på produkten
    private String name;

    // Pris på produkten
    private BigDecimal price;

    // Tom konstruktor (krävs av vissa ramverk)
    public ProductDTO() {}

    // Konstruktor för att snabbt skapa ett ProductDTO-objekt
    public ProductDTO(Long id, String name, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters och setters för alla fält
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
}
