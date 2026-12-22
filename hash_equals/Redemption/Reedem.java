package hash_equals.Redemption;

import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class Reedem {

    static class Customer {

        private final String email;
        private final String name;
        //initialized in the constructor

        public Customer(String email, String name) {
            this.email = email.strip().toLowerCase(Locale.ROOT);
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true; // is object and o same?

            }
            if (o == null || getClass() != o.getClass()) {
                return false; // is o customer?

            }
            Customer customer = (Customer) o;
            return Objects.equals(email, customer.email);
        }

        @Override
        public int hashCode() {
            return Objects.hash(email);
        }

    }

    void main() {
        Set<Customer> redeemed = new HashSet<>();
        System.out.println(redeemed.add(new Customer("ram@gmail.com", "Ram")));
        System.out.println(redeemed.add(new Customer("ram@gmail.com", "Ram")));
        System.out.println(redeemed.add(new Customer(" RAM@gmail.com ", "Ram K.")));

        Customer ram = new Customer("ram@gmail.com", "Ram");
        Customer sita = new Customer("sita@gmail.com", "Sita");
        System.out.println(ram.equals(sita));
    }
}
