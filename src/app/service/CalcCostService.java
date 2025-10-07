package app.service;

import app.entity.Product;
import app.model.CalcCost;
import app.model.CalcCostBase;
import app.model.CalcCostDelivery;

public class CalcCostService {
    private final CalcCostBase CALC_COST_BASE;
    private final CalcCostDelivery CALC_COST_DELIVERY;
    private final Product PRODUCT;

    public CalcCostService(Product product) {
        CALC_COST_BASE = new CalcCostBase();
        CALC_COST_DELIVERY = new CalcCostDelivery();
        PRODUCT = product;
    }

    public double getBaseCost() {
        return getCost(CALC_COST_BASE);
    }

    public double getCostDelivery() {
        return getCost(CALC_COST_DELIVERY);
    }

    private double getCost(CalcCost calcCost) {
        return calcCost.calcCost(PRODUCT);
    }

    public CalcCostBase getCalcCostBase() {
        return CALC_COST_BASE;
    }

    public CalcCostDelivery getCalcCostDelivery() {
        return CALC_COST_DELIVERY;
    }
}
