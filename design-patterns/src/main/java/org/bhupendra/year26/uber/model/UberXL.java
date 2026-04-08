package org.bhupendra.year26.uber.model;

public class UberXL extends Product {

    public UberXL(String id, ProductType productType) {
        super(id, productType);
    }

    @Override
    public double getBaseFare() {
        return 25;
    }

    @Override
    public double getPerKmFare() {
        return 2.5;
    }

    @Override
    public double getPerMinFare() {
        return 3.5;
    }
}
