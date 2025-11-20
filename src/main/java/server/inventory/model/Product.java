package server.inventory.model;

import java.io.Serializable;

/**
 * Product model.
 * Builder pattern implemented for safe construction.
 * Prototype implemented via clone().
 */
public class Product implements Cloneable, Serializable {
    private Long id;
    private String sku;
    private String name;
    private String description;
    private double price;
    private int stock;

    private Product(Builder b) {
        this.id = b.id;
        this.sku = b.sku;
        this.name = b.name;
        this.description = b.description;
        this.price = b.price;
        this.stock = b.stock;
    }

    // getters and setters (only necessary ones shown)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSku() { return sku; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public Product clone() throws CloneNotSupportedException {
        try {
            return (Product) super.clone();
        } catch (CloneNotSupportedException e) {
            // fallback to manual copy
            return new Builder()
                    .id(this.id)
                    .sku(this.sku)
                    .name(this.name)
                    .description(this.description)
                    .price(this.price)
                    .stock(this.stock)
                    .build();
        }
    }

    public static class Builder {
        private Long id;
        private String sku;
        private String name;
        private String description;
        private double price;
        private int stock;

        public Builder id(Long id){ this.id = id; return this; }
        public Builder sku(String sku){ this.sku = sku; return this; }
        public Builder name(String name){ this.name = name; return this; }
        public Builder description(String description){ this.description = description; return this; }
        public Builder price(double price){ this.price = price; return this; }
        public Builder stock(int stock){ this.stock = stock; return this; }
        public Product build(){ return new Product(this); }
    }
}
