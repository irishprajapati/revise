package Generics.Test;

public class Record2 {

    void main() {
        AuditRecord<Double> salary = new AuditRecord<>("salary", 50000.0, 60000.0);
        AuditRecord<String> dept = new AuditRecord<>("department", "Finance", "Finance");
        AuditRecord<String> email = new AuditRecord<>("email", null, "ram@test.com");
        AuditRecord<Boolean> active = new AuditRecord<>("active", true, false);

        System.out.println(salary + " | changed: " + salary.hasChanged());
        System.out.println(dept + " | changed: " + dept.hasChanged());
        System.out.println(email + " | changed: " + email.hasChanged());
        System.out.println(active + " | changed: " + active.hasChanged());

        try {
            new AuditRecord<String>(" ", "a", "b");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

    }

}

class AuditRecord<T> {

    private String fieldName;
    T oldValue;
    T newValue;

    public AuditRecord(String fieldName, T newValue, T oldValue) {
        this.fieldName = fieldName;
        this.newValue = newValue;
        this.oldValue = oldValue;
    }

    public String getFieldName() {
        return fieldName;
    }

    public T getOldValue() {
        return oldValue;
    }

    public T getNewValue() {
        return newValue;
    }

    boolean hasChanged() {
        if (oldValue != null) {
            return newValue != null;
        }
        return newValue.equals(oldValue);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AuditRecord{");
        sb.append("fieldName=").append(fieldName);
        sb.append(", oldValue=").append(oldValue);
        sb.append(", newValue=").append(newValue);
        sb.append('}');
        return sb.toString();
    }

}
