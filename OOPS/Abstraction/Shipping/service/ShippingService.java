package OOPS.Abstraction.Shipping.service;

import java.util.List;

import OOPS.Abstraction.Shipping.model.Shipment;

public class ShippingService {

    public void printInvoice(List<Shipment> shipments) {
        double sum = 0;
        for (Shipment s : shipments) {
            double total = s.calculateTotalCost();
            System.out.printf("%s | Rs. %.2f%n", s, total);
            sum = sum + total;
        }
        System.out.printf("Total: Rs. %.2f%n", sum);
    }
}
