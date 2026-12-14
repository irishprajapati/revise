package OOPS.Abstraction.Shipping.model;

public class ExpressShipment extends Shipment {

    private static final double BASE_FEE = 250;
    private static final double RATE_PER_KG = 80;

    public ExpressShipment(String receiverName, double weightKg) {
        super(receiverName, weightKg);
    }

    @Override
    protected double calculateBaseCost() {
        return BASE_FEE + RATE_PER_KG * getWeightKg();
    }

    @Override
    public String getServiceName() {
        return "Express";
    }

}
