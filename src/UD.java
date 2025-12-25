import java.util.concurrent.Executor;

public final class Ud extends gh implements Executor {
    public static final Ud A;
    public static final yc B;

    static {
        Ud.A = new Ud();  // initializer: Lyc;-><init>()V
        QJ qJ0 = QJ.A;
        int v = pl.P("kotlinx.coroutines.io.parallelism", (0x40 < qG.a ? qG.a : 0x40), 0, 0, 12);
        if(v < 1) {
            throw new IllegalArgumentException(("Expected positive parallelism level, but got " + v).toString());
        }
        if(v < YG.d) {
            qJ0 = new hp(v);
        }
        Ud.B = qJ0;
    }

    @Override
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override
    public final void execute(Runnable runnable0) {
        this.g(Hg.z, runnable0);
    }

    @Override  // yc
    public final void g(xc xc0, Runnable runnable0) {
        Ud.B.g(xc0, runnable0);
    }

    @Override  // yc
    public final String toString() {
        return "Dispatchers.IO";
    }
}

