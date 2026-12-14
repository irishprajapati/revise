package OOPS.Abstraction.Shipping.model;

public class InternationalShipment extends Shipment {

    private static final double BASE_FEE = 1500;
    private static final double RATE_PER_KG = 400;

    private final String Country;

    public InternationalShipment(String receiverName, double weightKg, String Country) {
        super(receiverName, weightKg);
        if (Country == null || Country.isBlank()) {
            throw new IllegalArgumentException("Country must not be empty");
        }
        this.Country = Country;
    }

    @Override
    protected double calculateBaseCost() {
        return BASE_FEE + RATE_PER_KG * getWeightKg();
    }

    @Override
    public String getServiceName() {
        return "International";
    }

}
