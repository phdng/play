import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;

public abstract class aL {
    public final HashMap a;
    public final LinkedHashSet b;
    public volatile boolean c;

    public aL() {
        this.a = new HashMap();
        this.b = new LinkedHashSet();
        this.c = false;
    }

    public static void a(Object object0) {
        if(object0 instanceof Closeable) {
            try {
                ((Closeable)object0).close();
            }
            catch(IOException iOException0) {
                throw new RuntimeException(iOException0);
            }
        }
    }
}

