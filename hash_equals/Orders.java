package hash_equals;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Orders {

    static class Order {

        private final String orderNo;
        private String status = "PENDING";

        Order(String orderNo) {
            this.orderNo = orderNo;
        }

        void pay() {
            status = "PAID";
        }

        @Override
        public boolean equals(Object o) {
            if (this != o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Order order = (Order) o;
            return Objects.equals(orderNo, order.orderNo)
                    && Objects.equals(status, order.status);
        }

        @Override
        public int hashCode() {
            return Objects.hash(orderNo, status);
        }
    }

    void main() {
        Set<Order> active = new HashSet<>();
        Order order = new Order("ORD-1");
        active.add(order);

        order.pay();

        System.out.println(active.contains(order));
        System.out.println(active.remove(order));
        System.out.println(active.size());
    }

}
