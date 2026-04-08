package org.bhupendra.year26.uber.model;

public abstract class Product {
    private String id;
    private ProductType productType;

    public Product(String id, ProductType productType) {
        this.id = id;
        this.productType = productType;
    }

    public String getId() {
        return id;
    }

    public ProductType getProductType() {
        return productType;
    }

    public abstract double getBaseFare();

    public abstract double getPerKmFare();

    public abstract double getPerMinFare();
}
