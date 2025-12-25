import java.util.Collection;

public abstract class L9 extends K9 {
    public static void L(Collection collection0, Iterable iterable0) {
        if(iterable0 instanceof Collection) {
            collection0.addAll(((Collection)iterable0));
            return;
        }
        for(Object object0: iterable0) {
            collection0.add(object0);
        }
    }
}

