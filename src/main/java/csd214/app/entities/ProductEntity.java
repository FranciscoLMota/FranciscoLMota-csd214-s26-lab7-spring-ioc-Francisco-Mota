package csd214.app.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "product_entity")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "product_id")
    private String productId;

    @Column(name = "title")
    private String title;

    @Column(name = "price", nullable = false)
    private double price;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return title;
    }

    public void setName(String name) {
        this.title = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public ProductEntity() {
        // Automatically generate a fallback UUID if instantiated directly [7]
        this.productId = java.util.UUID.randomUUID().toString();
    }

    public ProductEntity(String productId) {
        this.productId = productId;
    }

    protected ProductEntity(String productId, String title, double price) {
        this.productId = productId;
        this.title = title;
        this.price = price;
    }
}
