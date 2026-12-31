package hash_equals;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Cart {

    static class ItemKey {

        private final long productId;
        private final String size;

        ItemKey(long productId, String size) {
            this.productId = productId;
            this.size = size;
        }

        // TODO: equals and hashCode
        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ItemKey itemKey = (ItemKey) o;
            return Objects.equals(productId, itemKey.productId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(productId, size);
        }
    }

    void main() {
        Map<ItemKey, Integer> cart = new HashMap<>();

        // merge: new key -> store 1; existing key -> add 1 to its value
        cart.merge(new ItemKey(101, "M"), 1, Integer::sum);
        cart.merge(new ItemKey(101, "M"), 1, Integer::sum);
        cart.merge(new ItemKey(101, "L"), 1, Integer::sum);

        System.out.println(cart.size());
        System.out.println(cart.get(new ItemKey(101, "M")));
    }
}
