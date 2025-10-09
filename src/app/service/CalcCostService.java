package app.service;

import app.entity.Product;
import app.model.CalcCost;
import app.model.CalcCostBase;
import app.model.CalcCostDelivery;

public class CalcCostService {
    private static final CalcCostBase CALC_COST_BASE = new CalcCostBase();
    private static final CalcCostDelivery CALC_COST_DELIVERY = new CalcCostDelivery();
    private Product product;

    public CalcCostService(Product product) {
        this.product = product;
    }

    public double getBaseCost() {
        return getCost(CALC_COST_BASE);
    }

    public double getCostDelivery() {
        return getCost(CALC_COST_DELIVERY);
    }

    private double getCost(CalcCost calcCost) {
        return calcCost.calcCost(product);
    }

    public CalcCostBase getCalcCostBase() {
        return CALC_COST_BASE;
    }

    public CalcCostDelivery getCalcCostDelivery() {
        return CALC_COST_DELIVERY;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
