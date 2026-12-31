package Generics.Test;

public class Record {

    void main() {
        AuditRecord salary = new AuditRecord("salary", 500000, 700000);
        System.out.println(salary + " | changed: " + salary.hasChanged());
    }

}

class AuditRecord {

    String fieldName;
    Object oldValue;
    Object newValue;

    public AuditRecord(String fieldName, Object oldValue, Object newValue) {
        if (fieldName == null || fieldName.isBlank()) {
            throw new IllegalArgumentException("Field name must not be empty");
        }
        this.fieldName = fieldName;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Object getOldValue() {
        return oldValue;
    }

    public Object getNewValue() {
        return newValue;
    }

    boolean hasChanged() {
        if (oldValue == null) {
            return newValue != null;
        }
        return !oldValue.equals(newValue);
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
