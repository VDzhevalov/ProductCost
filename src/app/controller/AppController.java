package app.controller;

import app.model.CalcCostBase;
import app.model.CalcCostDelivery;
import app.utils.Constants;
import app.entity.Product;
import app.view.AppView;

import static app.utils.OutputFormatter.formatOutput;

public class AppController {
    private final AppView view = new AppView();

    public void getCosts(){
        String[] data = view.getData();
        Product product = new Product(data[0],
                Integer.parseInt(data[1]),
                Double.parseDouble(data[2]));

        CalcCostBase costBase = new CalcCostBase();
        double baseCost = costBase.calcCost(product);
        CalcCostDelivery costDelivery = new CalcCostDelivery();
        double deliveryCost = costDelivery.calcCost(product);

        String baseOutput = formatOutput(product, Constants.CURRENCY, baseCost);
        String deliveryOutput = formatOutput(product, Constants.CURRENCY, deliveryCost, costDelivery.getDeliveryPrice());

        view.getOutput(baseOutput);
        view.getOutput(deliveryOutput);
    }
}
