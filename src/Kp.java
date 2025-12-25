import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class Kp {
    public static final AtomicReferenceFieldUpdater A;
    public static final AtomicReferenceFieldUpdater B;
    private volatile Object _next;
    private volatile Object _prev;
    private volatile Object _removedRef;
    public static final AtomicReferenceFieldUpdater z;

    static {
        Kp.z = AtomicReferenceFieldUpdater.newUpdater(Kp.class, Object.class, "_next");
        Kp.A = AtomicReferenceFieldUpdater.newUpdater(Kp.class, Object.class, "_prev");
        Kp.B = AtomicReferenceFieldUpdater.newUpdater(Kp.class, Object.class, "_removedRef");
    }

    public Kp() {
        this._next = this;
        this._prev = this;
    }

    public final Kp g() {
        Kp kp1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0;
    alab1:
        while(true) {
            atomicReferenceFieldUpdater0 = Kp.A;
            Kp kp0 = (Kp)atomicReferenceFieldUpdater0.get(this);
            kp1 = kp0;
            while(true) {
                Kp kp2 = null;
            label_4:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = Kp.z;
                Object object0 = atomicReferenceFieldUpdater1.get(kp1);
                if(object0 == this) {
                    if(kp0 == kp1) {
                        return kp1;
                    }
                    do {
                        if(atomicReferenceFieldUpdater0.compareAndSet(this, kp0, kp1)) {
                            return kp1;
                        }
                    }
                    while(atomicReferenceFieldUpdater0.get(this) == kp0);
                    break;
                }
                if(this.p()) {
                    return null;
                }
                if(object0 == null) {
                    return kp1;
                }
                if(object0 instanceof tu) {
                    ((tu)object0).a(kp1);
                    break;
                }
                if(!(object0 instanceof kz)) {
                    kp2 = kp1;
                    kp1 = (Kp)object0;
                    goto label_4;
                }
                if(kp2 == null) {
                    break alab1;
                }
                Kp kp3 = ((kz)object0).a;
            label_26:
                if(!atomicReferenceFieldUpdater1.compareAndSet(kp2, kp1, kp3)) {
                    if(atomicReferenceFieldUpdater1.get(kp2) == kp1) {
                        goto label_26;
                    }
                    break;
                }
                kp1 = kp2;
            }
        }
        kp1 = (Kp)atomicReferenceFieldUpdater0.get(kp1);
        goto label_4;
    }

    public final void i(Kp kp0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Kp.A;
            Kp kp1 = (Kp)atomicReferenceFieldUpdater0.get(kp0);
            if(this.l() != kp0) {
                return;
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(kp0, kp1, this)) {
                    if(this.p()) {
                        kp0.g();
                    }
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(kp0) == kp1);
        }
    }

    public final Object l() {
        Object object0;
        while(true) {
            object0 = Kp.z.get(this);
            if(!(object0 instanceof tu)) {
                break;
            }
            ((tu)object0).a(this);
        }
        return object0;
    }

    public final Kp o() {
        Object object0 = this.l();
        kz kz0 = object0 instanceof kz ? ((kz)object0) : null;
        if(kz0 != null) {
            return kz0.a == null ? ((Kp)object0) : kz0.a;
        }
        return (Kp)object0;
    }

    public boolean p() {
        return this.l() instanceof kz;
    }

    @Override
    public String toString() {
        return new yo(1, 1, Fd.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + Fd.y(this);
    }
}

