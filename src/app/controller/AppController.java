package app.controller;

import app.model.CalcCostBase;
import app.model.CalcCostDelivery;
import app.Constants;
import app.entity.Product;

import java.util.Locale;

public class AppController {

    public void getCosts(){
        String[] data = getData();
        Product product = new Product(data[0],
                Integer.parseInt(data[1]),
                Double.parseDouble(data[2]));
        CalcCostBase costBase = new CalcCostBase();
        double baseCost = costBase.calcCost(product);
        CalcCostDelivery costDelivery = new CalcCostDelivery();
        double deliveryCost = costDelivery.calcCost(product);

        String baseOutput = String.format(
                Locale.US,
                "%s \nCost is %s %.1f",
                product, Constants.CURRENCY, baseCost
        );

        String deliveryOutput = String.format(
                Locale.US,
                "%s \nCost is %s %.1f \nDelivery price is %.1f",
                product, Constants.CURRENCY, deliveryCost, costDelivery.getDeliveryPrice()
        );

        getOutput(baseOutput);
        getOutput(deliveryOutput);
    }

    public String[] getData() {
        return new String[] {"abc", "5", "2.5"};
    }

    public void getOutput(String output) {
        System.out.println(output);
    }
}
