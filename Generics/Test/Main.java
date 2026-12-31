package Generics.Test;

public class Main {

    void main() {
        ApiResponse<String> r1 = new ApiResponse<>("Welcome ram", "OK", true);
        ApiResponse<Integer> r2 = new ApiResponse<>(42, "OK", true);
        ApiResponse<Employee> r3 = new ApiResponse<>(new Employee("Sita", "Finance"), "Found", true);
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        String text = r1.getData();
        int number = r2.getData() + 8;
        System.out.println(text.toUpperCase());
        System.out.println(number);
        System.out.println(r3.getData().getDepartment());
    }
}

class Employee {

    private final String name;
    private final String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    String getName() {
        return name;
    }

    String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employee[name=" + name + ", department=" + department + "]";
    }
}

class ApiResponse<T> {

    private boolean success;
    private String message;
    T data;

    public ApiResponse(T data, String message, boolean success) {
        this.data = data;
        this.message = message;
        this.success = success;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ApiResponse{");
        sb.append("success=").append(success);
        sb.append(", message=").append(message);
        sb.append(", data=").append(data);
        sb.append('}');
        return sb.toString();
    }

}
