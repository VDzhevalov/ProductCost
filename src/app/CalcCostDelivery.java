package app;
/**
 * Клас розрахунку вартості товару,
 * враховуючи вартість доставки.
 *
 */
public class CalcCostDelivery extends CalcCostBase {
    private static final double DELIVERY_RATE_BY_DEFAULT = 7.0;
    private static double deliveryPrice = DELIVERY_RATE_BY_DEFAULT;

    @Override
    public double calcCost(Product product) {
        return super.calcCost(product) + deliveryPrice;
    }

    public static double getDeliveryPrice() {
        return deliveryPrice;
    }

    public static void setDeliveryPrice(double deliveryPrice) {
        CalcCostDelivery.deliveryPrice = deliveryPrice;
    }
}
