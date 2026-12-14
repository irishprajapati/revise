package OOPS.Abstraction.Shipping.app;

import java.util.List;

import java.util.ArrayList;

import OOPS.Abstraction.Shipping.model.ExpressShipment;
import OOPS.Abstraction.Shipping.model.InternationalShipment;
import OOPS.Abstraction.Shipping.model.StandardShipment;
import OOPS.Abstraction.Shipping.service.ShippingService;
import OOPS.Abstraction.Shipping.model.Shipment;

public class Main {

    public static void main(String[] args) {
        List<Shipment> shipments = new ArrayList<>();
        shipments.add(new StandardShipment("ram", 2));
        shipments.add(new InternationalShipment("Test1", 10, "Germany"));
        shipments.add(new ExpressShipment("test2", 10));
        new ShippingService().printInvoice(shipments);

    }

}
