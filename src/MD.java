import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public final class Md extends dh implements Runnable {
    public static final Md H;
    public static final long I;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Md md0 = new Md();  // initializer: Ldh;-><init>()V
        Md.H = md0;
        md0.l(false);
        Md.I = TimeUnit.MILLISECONDS.toNanos(1000L);
    }

    @Override  // eh
    public final Thread k() {
        Thread thread0 = Md._thread;
        if(thread0 == null) {
            synchronized(this) {
                thread0 = Md._thread;
                if(thread0 == null) {
                    thread0 = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    Md._thread = thread0;
                    thread0.setDaemon(true);
                    thread0.start();
                }
            }
        }
        return thread0;
    }

    @Override
    public final void run() {
        long v2;
        long v1;
        HI.a.set(this);
        try {
            __monitor_enter(this);
            boolean z = Md.debugStatus == 2 || Md.debugStatus == 3;
            if(!z) {
                try {
                    Md.debugStatus = 1;
                    this.notifyAll();
                }
                finally {
                    __monitor_exit(this);
                }
                v1 = 0x7FFFFFFFFFFFFFFFL;
                while(true) {
                label_14:
                    Thread.interrupted();
                    v2 = this.r();
                    if(Long.compare(v2, 0x7FFFFFFFFFFFFFFFL) != 0) {
                        v1 = 0x7FFFFFFFFFFFFFFFL;
                        goto label_31;
                    }
                    goto label_19;
                }
            }
            goto label_40;
        }
        catch(Throwable throwable0) {
            goto label_43;
        }
    label_19:
        long v3 = System.nanoTime();
        if(v1 == 0x7FFFFFFFFFFFFFFFL) {
            v1 = Md.I + v3;
        }
        long v4 = v1 - v3;
        if(v4 <= 0L) {
            Md._thread = null;
            this.z();
            if(!this.x()) {
                this.k();
            }
            return;
        }
        if(v2 > v4) {
            v2 = v4;
        }
    label_31:
        if(v2 <= 0L) {
            goto label_14;
        }
        if(Md.debugStatus == 2 || Md.debugStatus == 3) {
            Md._thread = null;
            this.z();
            if(!this.x()) {
                this.k();
            }
            return;
        }
        try {
            LockSupport.parkNanos(this, v2);
            goto label_14;
        label_40:
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
        label_43:
            Md._thread = null;
            this.z();
            if(!this.x()) {
                this.k();
            }
            throw throwable0;
        }
        Md._thread = null;
        this.z();
        if(!this.x()) {
            this.k();
        }
    }

    @Override  // eh
    public final void t(long v, bh bh0) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override  // dh
    public final void u() {
        Md.debugStatus = 4;
        super.u();
    }

    @Override  // dh
    public final void v(Runnable runnable0) {
        if(Md.debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.v(runnable0);
    }

    public final void z() {
        __monitor_enter(this);
        boolean z = Md.debugStatus == 2 || Md.debugStatus == 3;
        try {
            if(!z) {
                return;
            }
            Md.debugStatus = 3;
            dh.E.set(this, null);
            dh.F.set(this, null);
            this.notifyAll();
        }
        finally {
            __monitor_exit(this);
        }
    }
}

