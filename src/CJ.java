import java.util.concurrent.atomic.AtomicBoolean;

public abstract class Cj {
    public static final AtomicBoolean a;
    public static final AtomicBoolean b;

    static {
        Cj.a = new AtomicBoolean(false);
        Cj.b = new AtomicBoolean(false);
    }
}

