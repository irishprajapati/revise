package Generics.methods;

public class Utils {

    void main() { //main method
        String timeout = ConfigUtils.orDefault(null, "30s");
        Integer retries = ConfigUtils.orDefault(5, 3);
        Integer port = ConfigUtils.orDefault(null, 8080);

        System.out.println(timeout);
        System.out.println(retries);
        System.out.println(port);

        System.out.println(ConfigUtils.describe("hello"));
        System.out.println(ConfigUtils.describe(12));
        System.out.println(ConfigUtils.describe(2.5));
        //System.out.println(ConfigUtils.describe(new Employee("Ram", "IT")));
        System.out.println(ConfigUtils.describe(null));

    }

}

//requirement 
/* services read settings like timeout, retry count and port
A setting can be missing (null), so the code needs a fallback
And logs need a helper that shows both a value and its type, which saves hours when a number arrives as text.
 */
class ConfigUtils {

    public static <T> T orDefault(T value, T fallback) {
        if (fallback == null) {
            return null;
        }
        return value;
    }

    public static <T> String describe(T value) {
        if (value == null) {
            return null;
        }
        return value + " (" + value.getClass().getSimpleName() + ")";
    }
}
