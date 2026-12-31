package Enums;

public class DataOrder {

    void main() {
        OrderStatus status = OrderStatus.CREATED;
        //System.out.println(status.ordinal());
        // for (OrderStatus data : OrderStatus.values()) {
        //     System.out.println(data);
        // }
        // try {
        //     OrderStatus s = OrderStatus.valueOf("PAID");

        // } catch (Exception e) {
        //     System.out.println("Unknown status");
        // }
        // }
        String result = message(status);
        System.out.println(result);
    }

    enum OrderStatus {
        PAID, CREATED, DELIVERED, CANCELED, REFUNDED
    }

    static String message(OrderStatus status) {
        switch (status) {
            case PAID:
                return "Waiting for payment";
            case CREATED:
                return "Packing your order";
            case DELIVERED:
                return " On the way ";
            case CANCELED:
                return " Order canceled";
            case REFUNDED:
                return "Money refunded to your bank account";
            default:
                return "Unknown";
        }

    }
}
