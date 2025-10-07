package app.model;

import app.entity.Product;

/**
 * Клас розрахунку вартості товару,
 * враховуючи вартість доставки.
 *
 */
public class CalcCostDelivery extends CalcCostBase {
    private static final double DELIVERY_RATE_BY_DEFAULT = 7.0;
    private double deliveryPrice = DELIVERY_RATE_BY_DEFAULT;

    @Override
    public double calcCost(Product product) {
        return super.calcCost(product) + deliveryPrice;
    }

    public double getDeliveryPrice() {
        return deliveryPrice;
    }

    public void setDeliveryPrice(double deliveryPrice) {
        this.deliveryPrice = deliveryPrice;
    }
}