package app;
/**
 * Клас базового розрахунку вартості товару
 *
 */
public class CalcCostBase {

    public double calcCost(Product product) {
        return product.getQuota() * product.getPrice();
    }
}