package com.jmk.basket.utility;

import com.jmk.basket.enums.ProductType;

public class PriceCalculator {

    public static double getPrice(ProductType productType, boolean isHuman, Long turnover) {
        if (isHuman) {
            return switch (productType) {
                case HIGH_END -> 1500;
                case MIDRANGE -> 800;
                case LAPTOP -> 1200;
            };
        }
        else {
            // Pro
            if (turnover != null && turnover > 10_000_000) {
                return switch (productType) {
                    case HIGH_END -> 1000;
                    case MIDRANGE -> 550;
                    case LAPTOP -> 900;
                };
            } else {
                return switch (productType) {
                    case HIGH_END -> 1150;
                    case MIDRANGE -> 600;
                    case LAPTOP -> 1000;
                };
            }

        }
    }
}
