import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class GC {
    private volatile int _availablePermits;
    public final H1 a;
    public static final AtomicReferenceFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicReferenceFieldUpdater d;
    private volatile long deqIdx;
    public static final AtomicLongFieldUpdater e;
    private volatile long enqIdx;
    public static final AtomicIntegerFieldUpdater f;
    private volatile Object head;
    private volatile Object tail;

    static {
        GC.b = AtomicReferenceFieldUpdater.newUpdater(GC.class, Object.class, "head");
        GC.c = AtomicLongFieldUpdater.newUpdater(GC.class, "deqIdx");
        GC.d = AtomicReferenceFieldUpdater.newUpdater(GC.class, Object.class, "tail");
        GC.e = AtomicLongFieldUpdater.newUpdater(GC.class, "enqIdx");
        GC.f = AtomicIntegerFieldUpdater.newUpdater(GC.class, "_availablePermits");
    }

    public GC(int v) {
        if(v < 0 || v > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1");
        }
        IC iC0 = new IC(0L, null, 2);
        this.head = iC0;
        this.tail = iC0;
        this._availablePermits = 1 - v;
        this.a = new H1(27, this);
    }

    public final void a(nt nt0) {
        Object object0;
        while(true) {
            int v = GC.f.getAndDecrement(this);
            if(v <= 1) {
                PJ pJ0 = PJ.a;
                H1 h10 = this.a;
                if(v > 0) {
                    nt0.t(pJ0, h10);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = GC.d;
                IC iC0 = (IC)atomicReferenceFieldUpdater0.get(this);
                long v1 = GC.e.getAndIncrement(this);
                EC eC0 = EC.H;
                long v2 = v1 / ((long)HC.f);
            alab1:
                while(true) {
                    object0 = Fd.u(iC0, v2, eC0);
                    if(Jk.F(object0)) {
                        break;
                    }
                    TB tB0 = Jk.B(object0);
                    while(true) {
                        TB tB1 = (TB)atomicReferenceFieldUpdater0.get(this);
                        if(tB1.B >= tB0.B) {
                            break alab1;
                        }
                        if(!tB0.i()) {
                            break;
                        }
                        do {
                            if(atomicReferenceFieldUpdater0.compareAndSet(this, tB1, tB0)) {
                                if(tB1.e()) {
                                    tB1.d();
                                }
                                break alab1;
                            }
                        }
                        while(atomicReferenceFieldUpdater0.get(this) == tB1);
                        if(tB0.e()) {
                            tB0.d();
                        }
                    }
                }
                IC iC1 = (IC)Jk.B(object0);
                int v3 = (int)(v1 % ((long)HC.f));
                AtomicReferenceArray atomicReferenceArray0 = iC1.D;
                do {
                    if(atomicReferenceArray0.compareAndSet(v3, null, nt0)) {
                        nt0.a(iC1, v3);
                        return;
                    }
                }
                while(atomicReferenceArray0.get(v3) == null);
                yg yg0 = HC.b;
                yg yg1 = HC.c;
                do {
                    if(atomicReferenceArray0.compareAndSet(v3, yg0, yg1)) {
                        nt0.t(pJ0, h10);
                        return;
                    }
                }
                while(atomicReferenceArray0.get(v3) == yg0);
            }
        }
    }

    // This method was un-flattened
    public final void b() {
        yg yg2;
        int v5;
        Object object1;
        Object object0;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0;
    alab1:
        while(true) {
            while(true) {
            alab3:
                do {
                    while(true) {
                    label_0:
                        atomicIntegerFieldUpdater0 = GC.f;
                        int v = atomicIntegerFieldUpdater0.getAndIncrement(this);
                        if(v >= 1) {
                            break alab1;
                        }
                        if(v >= 0) {
                            return;
                        }
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = GC.b;
                        IC iC0 = (IC)atomicReferenceFieldUpdater0.get(this);
                        long v1 = GC.c.getAndIncrement(this);
                        long v2 = v1 / ((long)HC.f);
                        FC fC0 = FC.H;
                    alab2:
                        while(true) {
                            object0 = Fd.u(iC0, v2, fC0);
                            if(Jk.F(object0)) {
                                break;
                            }
                            TB tB0 = Jk.B(object0);
                            while(true) {
                                TB tB1 = (TB)atomicReferenceFieldUpdater0.get(this);
                                if(tB1.B >= tB0.B) {
                                    break alab2;
                                }
                                if(!tB0.i()) {
                                    break;
                                }
                                do {
                                    if(atomicReferenceFieldUpdater0.compareAndSet(this, tB1, tB0)) {
                                        if(tB1.e()) {
                                            tB1.d();
                                        }
                                        break alab2;
                                    }
                                }
                                while(atomicReferenceFieldUpdater0.get(this) == tB1);
                                if(tB0.e()) {
                                    tB0.d();
                                }
                            }
                        }
                        IC iC1 = (IC)Jk.B(object0);
                        iC1.a();
                        if(Long.compare(iC1.B, v2) <= 0) {
                            int v3 = (int)(v1 % ((long)HC.f));
                            AtomicReferenceArray atomicReferenceArray0 = iC1.D;
                            object1 = atomicReferenceArray0.getAndSet(v3, HC.b);
                            if(object1 == null) {
                                int v4 = HC.a;
                                v5 = 0;
                            label_34:
                                if(v5 >= v4) {
                                    yg yg0 = HC.b;
                                    yg yg1 = HC.d;
                                label_37:
                                    if(atomicReferenceArray0.compareAndSet(v3, yg0, yg1)) {
                                        continue;
                                    }
                                    break;
                                }
                                goto label_40;
                            }
                            else {
                                continue alab3;
                            }
                        }
                    }
                    if(atomicReferenceArray0.get(v3) == yg0) {
                        goto label_37;
                    }
                    return;
                label_40:
                    if(atomicReferenceArray0.get(v3) != HC.c) {
                        ++v5;
                        goto label_34;
                    }
                    return;
                }
                while(object1 == HC.e);
                if(!(object1 instanceof T7)) {
                    throw new IllegalStateException(("unexpected: " + object1).toString());
                }
                yg2 = ((T7)object1).v(PJ.a, this.a);
                if(yg2 == null) {
                    goto label_0;
                }
                break;
            }
            ((T7)object1).s(yg2);
            return;
        }
        do {
            int v6 = atomicIntegerFieldUpdater0.get(this);
        }
        while(v6 > 1 && !atomicIntegerFieldUpdater0.compareAndSet(this, v6, 1));
        throw new IllegalStateException("The number of released permits cannot be greater than 1");
    }
}

