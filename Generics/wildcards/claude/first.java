package Generics.wildcards.claude;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class first {

    void main() {
        Repository<User, Integer> users = new InMemoryRepository<>();
        users.save(1, new User("Ram", "ram@test.com"));
        users.save(2, new User("Sita", "sita@test.com"));

        Repository<Product, String> products = new InMemoryRepository<>();
        products.save("P100", new Product("Keyboard", 2500));

        System.out.println(users.findById(1));
        System.out.println(users.findById(9));
        System.out.println(users.count());
        System.out.println(users.existsById(2));
        System.out.println(products.findById("P100"));

        users.deleteById(1);
        System.out.println(users.findAll());
        System.out.println(users.count());

        try {
            users.save(null, new User("X", "x@test.com"));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            users.deleteById(9);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

    }
}

interface Repository<T, ID> {

    void save(ID id, T item);

    T findById(ID id);

    List<T> findAll();

    boolean existsById(ID id);

    int count();

    void deleteById(ID id);
}

class User {

    private final String name;
    private final String email;

    User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "User[name=" + name + ", email=" + email + "]";
    }

}

class Product {

    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Product[");
        sb.append("name=").append(name);
        sb.append(", price=").append(price);
        sb.append(']');
        return sb.toString();
    }

}

class InMemoryRepository<T, ID> implements Repository<T, ID> {

    private final Map<ID, T> store = new LinkedHashMap<>();

    @Override
    public void save(ID id, T item) {
        if (id == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        if (item == null) {
            throw new IllegalArgumentException("Item must not be null");
        }
        store.put(id, item);
    }

    @Override
    public T findById(ID id) {
        if (id == null) {
            throw new IllegalArgumentException("id shouldnot be null");
        }
        return store.get(id);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public boolean existsById(ID id) {
        return store.containsKey(id);
    }

    @Override
    public int count() {
        return store.size();
    }

    @Override
    public void deleteById(ID id) {
        if (!store.containsKey(id)) {
            throw new IllegalArgumentException("Not found: " + id);
        }
        store.remove(id);
    }
}
