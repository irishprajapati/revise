package OOPS.Abstraction.Shipping.model;

public abstract class Shipment {
    //instance variable 

    private final String trackingId;
    private final String receiverName;
    private final double weightKg;

    //static variables
    private static int nextId = 5001;
    private static final double VAT_RATE = 0.13;

    public Shipment(String receiverName, double weightKg) {
        if (receiverName == null || receiverName.isBlank()) {
            throw new IllegalArgumentException("Receiver name must not be empty");
        }
        this.receiverName = receiverName;
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Weight must be positive");

        }
        this.weightKg = weightKg;
        this.trackingId = "SHP" + nextId;
        // increment nextId
        nextId++;
    }
    //getters for all three fields

    public String getReceiverName() {
        return receiverName;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getTrackingId() {
        return trackingId;
    }

    protected abstract double calculateBaseCost();

    public abstract String getServiceName();

    public final double calculateTotalCost() {
        double base = calculateBaseCost();
        return base + base * VAT_RATE;
    }

    @Override
    public String toString() {
        return "[" + trackingId + "]" + "[" + receiverName + "]" + "(" + getServiceName() + ")";
    }
}
