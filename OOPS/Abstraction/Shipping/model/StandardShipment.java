package OOPS.Abstraction.Shipping.model;

public class StandardShipment extends Shipment {

    private static final double BASE_FEE = 100;
    private static final double RATE_PER_KG = 50;

    public StandardShipment(String receiverName, double weightKg) {
        super(receiverName, weightKg);
    }

    @Override
    protected double calculateBaseCost() {
        return BASE_FEE + RATE_PER_KG * getWeightKg();
    }

    @Override
    public String getServiceName() {
        return "Standard";
    }
}
