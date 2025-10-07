package app.controller;

import app.model.CalcCostBase;
import app.model.CalcCostDelivery;
import app.service.CalcCostService;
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

        CalcCostService calcCostService = new CalcCostService(product);
        double baseCost = calcCostService.getBaseCost();
        double deliveryCost = calcCostService.getCostDelivery();

        String baseOutput = formatOutput(product, Constants.CURRENCY, baseCost);
        String deliveryOutput = formatOutput(product, Constants.CURRENCY, deliveryCost, calcCostService.getCalcCostDelivery().getDeliveryPrice());

        view.getOutput(baseOutput);
        view.getOutput(deliveryOutput);
    }
}
