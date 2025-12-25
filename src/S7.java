import java.util.concurrent.CancellationException;

public final class S7 extends CancellationException {
    public static final S7 z;

    static {
        S7.z = new S7();  // initializer: Ljava/util/concurrent/CancellationException;-><init>()V
    }

    @Override
    public final Throwable fillInStackTrace() {
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }
}

