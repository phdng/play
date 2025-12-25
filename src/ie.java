import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class Ie extends mB {
    public static final AtomicIntegerFieldUpdater D;
    private volatile int _decision;

    static {
        Ie.D = AtomicIntegerFieldUpdater.newUpdater(Ie.class, "_decision");
    }

    @Override  // mB
    public final void w(Object object0) {
        this.x(object0);
    }

    @Override  // mB
    public final void x(Object object0) {
    alab1:
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = Ie.D;
            switch(atomicIntegerFieldUpdater0.get(this)) {
                case 0: {
                    if(!atomicIntegerFieldUpdater0.compareAndSet(this, 0, 2)) {
                        break;
                    }
                    break alab1;
                }
                case 1: {
                    Fd.J(Lk.E0(this.C), qJ.e0(object0), null);
                    return;
                }
                default: {
                    throw new IllegalStateException("Already resumed");
                }
            }
        }
    }
}

