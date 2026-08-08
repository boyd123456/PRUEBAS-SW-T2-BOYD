package edu.pe.cibertec.saucedemo.ui;

public class CarritoPage {

    public static final String CART_LINK =
            "[data-test='shopping-cart-link']";

    public static final String CART_COUNTER =
            "[data-test='shopping-cart-badge']";

    public static String addProductButton(String productName) {
        return "[data-test='add-to-cart-" + formatProductName(productName) + "']";
    }

    public static String removeProductButton(String productName) {
        return "[data-test='remove-" + formatProductName(productName) + "']";
    }

    public static String productName(String productName) {
        return "[data-test='inventory-item-name']:has-text('" + productName + "')";
    }

    private static String formatProductName(String productName) {
        return productName
                .toLowerCase()
                .replace(" ", "-");
    }

    private CarritoPage() {
    }
}