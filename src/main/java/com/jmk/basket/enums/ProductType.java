package com.jmk.basket.enums;

public enum ProductType {
    HIGH_END("High-End"),
    MIDRANGE("Mid-Range"),
    LAPTOP("Laptop");

    private final String label;
    private ProductType(String label){
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
