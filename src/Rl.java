import java.util.concurrent.atomic.AtomicReference;

public abstract class RL {
    public static final AtomicReference a;

    static {
        RL.a = new AtomicReference(B1.p0);
    }
}

