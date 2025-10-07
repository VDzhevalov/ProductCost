package app.controller;

import app.entity.Product;
import app.service.CalcCostService;
import app.service.ProductService;
import app.utils.Constants;
import app.view.AppView;

import static app.utils.OutputFormatter.formatOutput;

public class AppController {
    private final AppView view = new AppView();
    private final ProductService  productService = new ProductService();

    public void getCosts() {
        Product product = productService.getProduct(view.getData());

        CalcCostService calcCostService = new CalcCostService(product);
        double baseCost = calcCostService.getBaseCost();
        double deliveryCost = calcCostService.getCostDelivery();

        String baseOutput = formatOutput(product, Constants.CURRENCY, baseCost);
        String deliveryOutput = formatOutput(product, Constants.CURRENCY, deliveryCost, calcCostService.getCalcCostDelivery().getDeliveryPrice());

        view.getOutput(baseOutput);
        view.getOutput(deliveryOutput);
    }
}
