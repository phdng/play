import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class V7 extends ma {
    private volatile int _resumed;
    public static final AtomicIntegerFieldUpdater c;

    static {
        V7.c = AtomicIntegerFieldUpdater.newUpdater(V7.class, "_resumed");
    }

    public V7(U7 u70, Throwable throwable0, boolean z) {
        if(throwable0 == null) {
            throwable0 = new CancellationException("Continuation " + u70 + " was cancelled normally");
        }
        super(throwable0, z);
        this._resumed = 0;
    }
}

