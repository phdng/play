import java.util.Objects;

public abstract class St {
    public static boolean a(Object object0, Object object1) {
        return Objects.equals(object0, object1);
    }

    public static int b(Object[] arr_object) {
        return Objects.hash(arr_object);
    }
}

