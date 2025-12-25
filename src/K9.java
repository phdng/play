import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class K9 extends J9 {
    public static void K(List list0, Comparator comparator0) {
        if(list0.size() > 1) {
            Collections.sort(list0, comparator0);
        }
    }
}

