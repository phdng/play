import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class U7 extends Je implements Gc, T7, iL {
    public final Pb C;
    public final xc D;
    public static final AtomicIntegerFieldUpdater E;
    public static final AtomicReferenceFieldUpdater F;
    public static final AtomicReferenceFieldUpdater G;
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    static {
        U7.E = AtomicIntegerFieldUpdater.newUpdater(U7.class, "_decisionAndIndex");
        U7.F = AtomicReferenceFieldUpdater.newUpdater(U7.class, Object.class, "_state");
        U7.G = AtomicReferenceFieldUpdater.newUpdater(U7.class, Object.class, "_parentHandle");
    }

    public U7(int v, Pb pb0) {
        super(v);
        this.C = pb0;
        this.D = pb0.i();
        this._decisionAndIndex = 0x1FFFFFFF;
        this._state = d1.z;
    }

    public final boolean A() {
        if(this.B == 2) {
            ((He)this.C).getClass();
            return He.G.get(((He)this.C)) != null;
        }
        return false;
    }

    public static void B(Nt nt0, Object object0) {
        throw new IllegalStateException(("It\'s prohibited to register multiple handlers, tried to register " + nt0 + ", already has " + object0).toString());
    }

    public String C() [...] // Potential decryptor

    public final void D() {
        Object object0;
        Throwable throwable0 = null;
        He he0 = this.C instanceof He ? ((He)this.C) : null;
        if(he0 != null) {
            while(true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = He.G;
                object0 = atomicReferenceFieldUpdater0.get(he0);
                yg yg0 = Fd.e;
                if(object0 != yg0) {
                    break;
                }
                while(true) {
                    if(atomicReferenceFieldUpdater0.compareAndSet(he0, yg0, this)) {
                        goto label_13;
                    }
                    if(atomicReferenceFieldUpdater0.get(he0) != yg0) {
                        break;
                    }
                }
            }
            if(!(object0 instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + object0).toString());
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(he0, object0, null)) {
                    throwable0 = (Throwable)object0;
                label_13:
                    if(throwable0 == null) {
                        return;
                    }
                    this.n();
                    this.u(throwable0);
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(he0) == object0);
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void E(int v, bj bj0, Object object0) {
        Object object1;
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = U7.F;
            object1 = atomicReferenceFieldUpdater0.get(this);
            if(!(object1 instanceof Nt)) {
                break;
            }
            Object object2 = U7.G(((Nt)object1), object0, v, bj0);
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, object2)) {
                    if(!this.A()) {
                        this.n();
                    }
                    this.o(v);
                    return;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object1);
        }
        if(object1 instanceof V7) {
            ((V7)object1).getClass();
            if(V7.c.compareAndSet(((V7)object1), 0, 1)) {
                if(bj0 != null) {
                    this.k(bj0, ((V7)object1).a);
                }
                return;
            }
        }
        throw new IllegalStateException(("Already resumed, but proposed with update " + object0).toString());
    }

    public final void F(yc yc0) {
        He he0 = this.C instanceof He ? ((He)this.C) : null;
        this.E(((he0 == null ? null : he0.C) == yc0 ? 4 : this.B), null, PJ.a);
    }

    // Deobfuscation rating: LOW(20)
    public static Object G(Nt nt0, Object object0, int v, bj bj0) {
        if(!(object0 instanceof ma) && Pr.t(v) && (bj0 != null || nt0 instanceof Ue)) {
            return nt0 instanceof Ue ? new ka(object0, ((Ue)nt0), bj0, null, 16) : new ka(object0, null, bj0, null, 16);
        }
        return object0;
    }

    @Override  // iL
    public final void a(TB tB0, int v) {
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = U7.E;
            int v1 = atomicIntegerFieldUpdater0.get(this);
            if((v1 & 0x1FFFFFFF) != 0x1FFFFFFF) {
                break;
            }
            if(atomicIntegerFieldUpdater0.compareAndSet(this, v1, (v1 >> 29 << 29) + v)) {
                this.y(tB0);
                return;
            }
        }
        throw new IllegalStateException("invokeOnCancellation should be called at most once");
    }

    @Override  // Je
    public final void b(Object object0, CancellationException cancellationException0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = U7.F;
            Object object1 = atomicReferenceFieldUpdater0.get(this);
            if(object1 instanceof Nt) {
                break;
            }
            if(object1 instanceof ma) {
                return;
            }
            if(object1 instanceof ka) {
                if(((ka)object1).e != null) {
                    throw new IllegalStateException("Must be called at most once");
                }
                ka ka0 = ka.a(((ka)object1), null, cancellationException0, 15);
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, ka0)) {
                        Ue ue0 = ((ka)object1).b;
                        if(ue0 != null) {
                            this.j(ue0, cancellationException0);
                        }
                        bj bj0 = ((ka)object1).c;
                        if(bj0 != null) {
                            this.k(bj0, cancellationException0);
                        }
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object1);
            }
            else {
                ka ka1 = new ka(object1, null, null, cancellationException0, 14);
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, ka1)) {
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object1);
            }
        }
        throw new IllegalStateException("Not completed");
    }

    @Override  // Je
    public final Pb c() {
        return this.C;
    }

    @Override  // Je
    public final Throwable d(Object object0) {
        Throwable throwable0 = super.d(object0);
        return throwable0 == null ? null : throwable0;
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Je
    public final Object e(Object object0) {
        return object0 instanceof ka ? ((ka)object0).a : object0;
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Gc
    public final Gc g() {
        return this.C instanceof Gc ? ((Gc)this.C) : null;
    }

    @Override  // Je
    public final Object h() {
        return U7.F.get(this);
    }

    @Override  // Pb
    public final xc i() {
        return this.D;
    }

    public final void j(Ue ue0, Throwable throwable0) {
        try {
            ue0.a(throwable0);
        }
        catch(Throwable throwable1) {
            oa oa0 = new oa("Exception in invokeOnCancellation handler for " + this, throwable1);  // initializer: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            Wl.D(this.D, oa0);
        }
    }

    public final void k(bj bj0, Throwable throwable0) {
        try {
            bj0.n(throwable0);
        }
        catch(Throwable throwable1) {
            oa oa0 = new oa("Exception in resume onCancellation handler for " + this, throwable1);  // initializer: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            Wl.D(this.D, oa0);
        }
    }

    @Override  // Pb
    public final void l(Object object0) {
        Throwable throwable0 = Ez.a(object0);
        if(throwable0 != null) {
            object0 = new ma(throwable0, false);
        }
        this.E(this.B, null, object0);
    }

    public final void m(TB tB0, Throwable throwable0) {
        xc xc0 = this.D;
        int v = U7.E.get(this);
        if((v & 0x1FFFFFFF) == 0x1FFFFFFF) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            tB0.g(v & 0x1FFFFFFF, xc0);
        }
        catch(Throwable throwable1) {
            Wl.D(xc0, new oa("Exception in invokeOnCancellation handler for " + this, throwable1));  // initializer: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = U7.G;
        Se se0 = (Se)atomicReferenceFieldUpdater0.get(this);
        if(se0 == null) {
            return;
        }
        se0.a();
        atomicReferenceFieldUpdater0.set(this, Lt.z);
    }

    public final void o(int v) {
    alab1:
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = U7.E;
            int v1 = atomicIntegerFieldUpdater0.get(this);
            switch(v1 >> 29) {
                case 0: {
                    if(!atomicIntegerFieldUpdater0.compareAndSet(this, v1, 0x40000000 + (0x1FFFFFFF & v1))) {
                        break;
                    }
                    break alab1;
                }
                case 1: {
                    Pb pb0 = this.C;
                    if(v != 4 && pb0 instanceof He && Pr.t(v) == Pr.t(this.B)) {
                        yc yc0 = ((He)pb0).C;
                        xc xc0 = ((He)pb0).D.i();
                        if(yc0.h()) {
                            yc0.g(xc0, this);
                            return;
                        }
                        eh eh0 = HI.a();
                        if(eh0.o()) {
                            eh0.j(this);
                            return;
                        }
                        eh0.l(true);
                        try {
                            Pr.y(this, pb0, true);
                            while(eh0.s()) {
                            }
                        }
                        catch(Throwable throwable0) {
                            this.f(throwable0, null);
                        }
                        finally {
                            eh0.i(true);
                        }
                        return;
                    }
                    Pr.y(this, pb0, v == 4);
                    return;
                }
                default: {
                    throw new IllegalStateException("Already resumed");
                }
            }
        }
    }

    public Throwable p(xm xm0) {
        return xm0.G();
    }

    public final Object q() {
        boolean z = this.A();
    alab1:
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = U7.E;
            int v = atomicIntegerFieldUpdater0.get(this);
            switch(v >> 29) {
                case 0: {
                    if(!atomicIntegerFieldUpdater0.compareAndSet(this, v, 0x20000000 + (0x1FFFFFFF & v))) {
                        break;
                    }
                    break alab1;
                }
                case 2: {
                    if(z) {
                        this.D();
                    }
                    Object object0 = U7.F.get(this);
                    if(object0 instanceof ma) {
                        throw ((ma)object0).a;
                    }
                    if(Pr.t(this.B)) {
                        om om0 = (om)this.D.c(B1.T);
                        if(om0 != null && !om0.b()) {
                            CancellationException cancellationException0 = ((xm)om0).G();
                            this.b(object0, cancellationException0);
                            throw cancellationException0;
                        }
                    }
                    return this.e(object0);
                }
                default: {
                    throw new IllegalStateException("Already suspended");
                }
            }
        }
        if(((Se)U7.G.get(this)) == null) {
            this.w();
        }
        if(z) {
            this.D();
        }
        return Fc.z;
    }

    public final void r() {
        Se se0 = this.w();
        if(se0 == null) {
            return;
        }
        if(!(U7.F.get(this) instanceof Nt)) {
            se0.a();
            U7.G.set(this, Lt.z);
        }
    }

    @Override  // T7
    public final void s(Object object0) {
        this.o(this.B);
    }

    @Override  // T7
    public final void t(Object object0, bj bj0) {
        this.E(this.B, bj0, object0);
    }

    @Override
    public final String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("CancellableContinuation");
        stringBuilder0.append('(');
        stringBuilder0.append(Fd.N(this.C));
        stringBuilder0.append("){");
        Object object0 = U7.F.get(this);
        if(object0 instanceof Nt) {
            s = "Active";
        }
        else {
            s = object0 instanceof V7 ? "Cancelled" : "Completed";
        }
        stringBuilder0.append(s);
        stringBuilder0.append("}@");
        stringBuilder0.append(Fd.y(this));
        return stringBuilder0.toString();
    }

    @Override  // T7
    public final boolean u(Throwable throwable0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = U7.F;
            Object object0 = atomicReferenceFieldUpdater0.get(this);
            boolean z = false;
            if(!(object0 instanceof Nt)) {
                return false;
            }
            if(object0 instanceof Ue || object0 instanceof TB) {
                z = true;
            }
            V7 v70 = new V7(this, throwable0, z);
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, v70)) {
                    if(((Nt)object0) instanceof Ue) {
                        this.j(((Ue)object0), throwable0);
                    }
                    else if(((Nt)object0) instanceof TB) {
                        this.m(((TB)object0), throwable0);
                    }
                    if(!this.A()) {
                        this.n();
                    }
                    this.o(this.B);
                    return true;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
        }
    }

    @Override  // T7
    public final yg v(Object object0, bj bj0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = U7.F;
            Object object1 = atomicReferenceFieldUpdater0.get(this);
            yg yg0 = Wl.a;
            if(!(object1 instanceof Nt)) {
                break;
            }
            Object object2 = U7.G(((Nt)object1), object0, this.B, bj0);
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object1, object2)) {
                    if(!this.A()) {
                        this.n();
                        return yg0;
                    }
                    return yg0;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object1);
        }
        return null;
    }

    public final Se w() {
        om om0 = (om)this.D.c(B1.T);
        if(om0 == null) {
            return null;
        }
        Se se0 = ol.C(om0, true, new Z8(this), 2);
        while(!U7.G.compareAndSet(this, null, se0) && U7.G.get(this) == null) {
        }
        return se0;
    }

    public final void x(bj bj0) {
        this.y((bj0 instanceof Ue ? ((Ue)bj0) : new Ue(1, bj0)));
    }

    public final void y(Nt nt0) {
        Object object0;
        while(true) {
            Throwable throwable0 = null;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = U7.F;
            object0 = atomicReferenceFieldUpdater0.get(this);
            if(object0 instanceof d1) {
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, nt0)) {
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
            }
            else {
                if((object0 instanceof Ue ? true : object0 instanceof TB)) {
                    break;
                }
                if(object0 instanceof ma) {
                    ma ma0 = (ma)object0;
                    ma0.getClass();
                    if(ma.b.compareAndSet(ma0, 0, 1)) {
                        if(object0 instanceof V7) {
                            if(!(object0 instanceof ma)) {
                                ma0 = null;
                            }
                            if(ma0 != null) {
                                throwable0 = ma0.a;
                            }
                            if(nt0 instanceof Ue) {
                                this.j(((Ue)nt0), throwable0);
                                return;
                            }
                            this.m(((TB)nt0), throwable0);
                        }
                        return;
                    }
                    U7.B(nt0, object0);
                    throw null;
                }
                if(object0 instanceof ka) {
                    if(((ka)object0).b == null) {
                        if(nt0 instanceof TB) {
                            return;
                        }
                        Throwable throwable1 = ((ka)object0).e;
                        if(throwable1 != null) {
                            this.j(((Ue)nt0), throwable1);
                            return;
                        }
                        ka ka0 = ka.a(((ka)object0), ((Ue)nt0), null, 29);
                        do {
                            if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, ka0)) {
                                return;
                            }
                        }
                        while(atomicReferenceFieldUpdater0.get(this) == object0);
                        continue;
                    }
                    U7.B(nt0, object0);
                    throw null;
                }
                if(nt0 instanceof TB) {
                    return;
                }
                ka ka1 = new ka(object0, ((Ue)nt0), null, null, 28);
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, ka1)) {
                        return;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
            }
        }
        U7.B(nt0, object0);
        throw null;
    }

    public final boolean z() {
        return U7.F.get(this) instanceof Nt;
    }
}

