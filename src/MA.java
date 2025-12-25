import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public class ma {
    private volatile int _handled;
    public final Throwable a;
    public static final AtomicIntegerFieldUpdater b;

    static {
        ma.b = AtomicIntegerFieldUpdater.newUpdater(ma.class, "_handled");
    }

    public ma(Throwable throwable0, boolean z) {
        this.a = throwable0;
        this._handled = z;
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + '[' + this.a + ']';
    }
}

