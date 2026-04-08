package org.bhupendra.year26.uber.model;

public class UberGo extends Product {

    public UberGo(String id, ProductType productType) {
        super(id, productType);
    }

    @Override
    public double getBaseFare() {
        return 20;
    }

    @Override
    public double getPerKmFare() {
        return 2;
    }

    @Override
    public double getPerMinFare() {
        return 3;
    }
}
