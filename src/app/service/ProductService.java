package app.service;

import app.entity.Product;

public class ProductService {

    public Product getProduct(String[] data) {
        if (data == null || data.length != 3) {
            throw new IllegalArgumentException("Wrong data provided");
        }
        return new Product(data[0],
                Integer.parseInt(data[1]),
                Double.parseDouble(data[2]));
    }
}
