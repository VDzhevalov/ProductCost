package app.model;

import app.entity.Product;

/**
 * Клас базового розрахунку вартості товару
 *
 */
public class CalcCostBase {

    public double calcCost(Product product) {
        return product.getQuota() * product.getPrice();
    }
}