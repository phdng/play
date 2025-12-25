import java.util.Iterator;

public final class Ng implements LC {
    public static final Ng a;

    static {
        Ng.a = new Ng();  // initializer: Ljava/lang/Object;-><init>()V
    }

    // Detected as a lambda implementation
    @Override  // LC
    public final Iterator iterator() [...]
}

