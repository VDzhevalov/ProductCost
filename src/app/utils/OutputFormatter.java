package app.utils;

import app.entity.Product;

import java.util.Locale;

public class OutputFormatter {
    private static final String BASE_FORMAT = "%s \nCost is %s %.1f";

    public static String formatOutput(Product product, String currency, double baseCost) {
        return String.format(
                Locale.US,
                BASE_FORMAT,
                product, currency, baseCost
        );
    }

    public static String formatOutput(Product product, String currency, double deliveryCost, double deliveryPrice) {
        return String.format(
                Locale.US,
                BASE_FORMAT + "\nDelivery price is %.1f",
                product, currency, deliveryCost, deliveryPrice
        );
    }
}
