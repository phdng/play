import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class G9 extends CM {
    public static ArrayList E(Object[] arr_object) {
        return arr_object.length == 0 ? new ArrayList() : new ArrayList(new f5(arr_object, true));
    }

    public static int F(List list0) {
        return list0.size() - 1;
    }

    public static List G(Object[] arr_object) {
        return arr_object.length > 0 ? Arrays.asList(arr_object) : Jg.z;
    }

    public static ArrayList H(Object[] arr_object) {
        return arr_object.length == 0 ? new ArrayList() : new ArrayList(new f5(arr_object, true));
    }

    public static void I() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}

