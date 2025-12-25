import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class Lp {
    private volatile Object _cur;
    public static final AtomicReferenceFieldUpdater a;

    static {
        Lp.a = AtomicReferenceFieldUpdater.newUpdater(Lp.class, Object.class, "_cur");
    }

    public Lp() {
        this._cur = new Np(8, false);
    }

    public final boolean a(Runnable runnable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Lp.a;
            Np np0 = (Np)atomicReferenceFieldUpdater0.get(this);
            int v = np0.a(runnable0);
            switch(v) {
                case 0: {
                    return true;
                label_6:
                    if(v != 2) {
                        continue;
                    }
                    return false;
                }
                case 1: {
                    Np np1 = np0.c();
                    break;
                }
                default: {
                    goto label_6;
                }
            }
        label_9:
            if(!atomicReferenceFieldUpdater0.compareAndSet(this, np0, np1) && atomicReferenceFieldUpdater0.get(this) == np0) {
                break;
            }
        }
        goto label_9;
    }

    public final void b() {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Lp.a;
            Np np0 = (Np)atomicReferenceFieldUpdater0.get(this);
            if(np0.b()) {
                break;
            }
            Np np1 = np0.c();
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, np0, np1) && atomicReferenceFieldUpdater0.get(this) == np0) {
            }
        }
    }

    public final int c() {
        Np np0 = (Np)Lp.a.get(this);
        np0.getClass();
        long v = Np.f.get(np0);
        return ((int)((v & 0xFFFFFFFC0000000L) >> 30)) - ((int)(0x3FFFFFFFL & v)) & 0x3FFFFFFF;
    }

    public final Object d() {
        Object object0;
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Lp.a;
            Np np0 = (Np)atomicReferenceFieldUpdater0.get(this);
            object0 = np0.d();
            if(object0 != Np.g) {
                break;
            }
            Np np1 = np0.c();
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, np0, np1) && atomicReferenceFieldUpdater0.get(this) == np0) {
            }
        }
        return object0;
    }
}

