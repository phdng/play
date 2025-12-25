import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class xm implements Yv, om {
    public static final AtomicReferenceFieldUpdater A;
    private volatile Object _parentHandle;
    private volatile Object _state;
    public static final AtomicReferenceFieldUpdater z;

    static {
        xm.z = AtomicReferenceFieldUpdater.newUpdater(xm.class, Object.class, "_state");
        xm.A = AtomicReferenceFieldUpdater.newUpdater(xm.class, Object.class, "_parentHandle");
    }

    public xm(boolean z) {
        this._state = z ? qJ.z : qJ.y;
    }

    public final boolean A(Throwable throwable0) {
        if(this.Q()) {
            return true;
        }
        a9 a90 = (a9)xm.A.get(this);
        return a90 == null || a90 == Lt.z ? throwable0 instanceof CancellationException : a90.e(throwable0) || throwable0 instanceof CancellationException;
    }

    public String B() [...] // Potential decryptor

    // Deobfuscation rating: LOW(40)
    public boolean C(Throwable throwable0) {
        return throwable0 instanceof CancellationException ? true : this.y(throwable0) && this.I();
    }

    public final void D(Xk xk0, Object object0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = xm.A;
        a9 a90 = (a9)atomicReferenceFieldUpdater0.get(this);
        if(a90 != null) {
            a90.a();
            atomicReferenceFieldUpdater0.set(this, Lt.z);
        }
        oa oa0 = null;
        ma ma0 = object0 instanceof ma ? ((ma)object0) : null;
        Throwable throwable0 = ma0 == null ? null : ma0.a;
        if(xk0 instanceof sm) {
            try {
                ((sm)xk0).q(throwable0);
            }
            catch(Throwable throwable1) {
                this.N(new oa("Exception in completion handler " + xk0 + " for " + this, throwable1));  // initializer: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
            return;
        }
        Kt kt0 = xk0.f();
        if(kt0 != null) {
            for(Kp kp0 = (Kp)kt0.l(); !Jk.j(kp0, kt0); kp0 = kp0.o()) {
                if(kp0 instanceof sm) {
                    sm sm0 = (sm)kp0;
                    try {
                        sm0.q(throwable0);
                    }
                    catch(Throwable throwable2) {
                        if(oa0 == null) {
                            oa0 = new oa("Exception in completion handler " + sm0 + " for " + this, throwable2);  // initializer: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                        }
                        else {
                            Fd.k(oa0, throwable2);
                        }
                    }
                }
            }
            if(oa0 != null) {
                this.N(oa0);
            }
        }
    }

    public final Throwable E(Object object0) {
        Throwable throwable0;
        CancellationException cancellationException0 = null;
        if((object0 == null ? true : object0 instanceof Throwable)) {
            return ((Throwable)object0) == null ? new pm("Job was cancelled", null, this) : ((Throwable)object0);
        }
        Object object1 = ((xm)(((Yv)object0))).L();
        if(object1 instanceof vm) {
            throwable0 = ((vm)object1).c();
        }
        else if(object1 instanceof ma) {
            throwable0 = ((ma)object1).a;
        }
        else if(!(object1 instanceof Xk)) {
            throwable0 = null;
        }
        else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + object1).toString());
        }
        if(throwable0 instanceof CancellationException) {
            cancellationException0 = (CancellationException)throwable0;
        }
        return cancellationException0 == null ? new pm("Parent job is " + xm.Z(object1), throwable0, ((xm)(((Yv)object0)))) : cancellationException0;
    }

    public final Object F(vm vm0, Object object0) {
        Throwable throwable1;
        Throwable throwable0 = null;
        ma ma0 = object0 instanceof ma ? ((ma)object0) : null;
        if(ma0 != null) {
            throwable0 = ma0.a;
        }
        synchronized(vm0) {
            vm0.d();
            ArrayList arrayList0 = vm0.g(throwable0);
            throwable1 = this.H(vm0, arrayList0);
            if(throwable1 != null && arrayList0.size() > 1) {
                Set set0 = Collections.newSetFromMap(new IdentityHashMap(arrayList0.size()));
                for(Object object1: arrayList0) {
                    Throwable throwable2 = (Throwable)object1;
                    if(throwable2 != throwable1 && !(throwable2 instanceof CancellationException) && set0.add(throwable2)) {
                        Fd.k(throwable1, throwable2);
                    }
                }
            }
        }
        if(throwable1 != null && throwable1 != throwable0) {
            object0 = new ma(throwable1, false);
        }
        if(throwable1 != null && (this.A(throwable1) || this.M(throwable1))) {
            ((ma)object0).getClass();
            ma.b.compareAndSet(((ma)object0), 0, 1);
        }
        this.V(object0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = xm.z;
        Yk yk0 = object0 instanceof Xk ? new Yk(((Xk)object0)) : object0;
        while(!atomicReferenceFieldUpdater0.compareAndSet(this, vm0, yk0) && atomicReferenceFieldUpdater0.get(this) == vm0) {
        }
        this.D(vm0, object0);
        return object0;
    }

    public final CancellationException G() {
        Object object0 = this.L();
        CancellationException cancellationException0 = null;
        if(object0 instanceof vm) {
            Throwable throwable0 = ((vm)object0).c();
            if(throwable0 == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            String s = this.getClass().getSimpleName() + " is cancelling";
            if(throwable0 instanceof CancellationException) {
                cancellationException0 = (CancellationException)throwable0;
            }
            if(cancellationException0 != null) {
                return cancellationException0;
            }
            if(s == null) {
                s = "Job was cancelled";
            }
            return new pm(s, throwable0, this);
        }
        if(object0 instanceof Xk) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if(object0 instanceof ma) {
            Throwable throwable1 = ((ma)object0).a;
            if(throwable1 instanceof CancellationException) {
                cancellationException0 = (CancellationException)throwable1;
            }
            return cancellationException0 == null ? new pm("Job was cancelled", throwable1, this) : cancellationException0;
        }
        return new pm(this.getClass().getSimpleName() + " has completed normally", null, this);
    }

    public final Throwable H(vm vm0, ArrayList arrayList0) {
        if(arrayList0.isEmpty()) {
            return vm0.d() ? new pm("Job was cancelled", null, this) : null;
        }
        Object object0 = null;
        for(Object object1: arrayList0) {
            if(!(((Throwable)object1) instanceof CancellationException)) {
                object0 = object1;
                break;
            }
        }
        if(((Throwable)object0) != null) {
            return (Throwable)object0;
        }
        Throwable throwable0 = (Throwable)arrayList0.get(0);
        if(throwable0 instanceof NI) {
            for(Object object2: arrayList0) {
                if(((Throwable)object2) != throwable0 && ((Throwable)object2) instanceof NI) {
                    return ((Throwable)object2) == null ? throwable0 : ((Throwable)object2);
                }
                if(false) {
                    break;
                }
            }
            return throwable0;
        }
        return throwable0;
    }

    public boolean I() {
        return true;
    }

    public boolean J() {
        return this instanceof ja;
    }

    public final Kt K(Xk xk0) {
        Kt kt0 = xk0.f();
        if(kt0 == null) {
            if(xk0 instanceof Dg) {
                return new Kt();  // initializer: LKp;-><init>()V
            }
            if(!(xk0 instanceof sm)) {
                throw new IllegalStateException(("State should have list: " + xk0).toString());
            }
            this.X(((sm)xk0));
            return null;
        }
        return kt0;
    }

    public final Object L() {
        Object object0;
        while(true) {
            object0 = xm.z.get(this);
            if(!(object0 instanceof tu)) {
                break;
            }
            ((tu)object0).a(this);
        }
        return object0;
    }

    public boolean M(Throwable throwable0) {
        return false;
    }

    public void N(oa oa0) {
        throw oa0;
    }

    public final void O(om om0) {
        Lt lt0 = Lt.z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = xm.A;
        if(om0 == null) {
            atomicReferenceFieldUpdater0.set(this, lt0);
            return;
        }
    alab1:
        while(true) {
            switch(((xm)om0).Y(((xm)om0).L())) {
                case 0: 
                case 1: {
                    break alab1;
                }
            }
        }
        a9 a90 = (a9)ol.C(((xm)om0), true, new b9(this), 2);
        atomicReferenceFieldUpdater0.set(this, a90);
        if(!(this.L() instanceof Xk)) {
            a90.a();
            atomicReferenceFieldUpdater0.set(this, lt0);
        }
    }

    public final Se P(boolean z, boolean z1, bj bj0) {
        Throwable throwable2;
        Object object0;
        Se se0;
        Throwable throwable0 = null;
        if(z) {
            se0 = bj0 instanceof qm ? ((qm)bj0) : null;
            if(se0 == null) {
                se0 = new cm(bj0);
            }
        }
        else {
            se0 = bj0 instanceof sm ? ((sm)bj0) : null;
            if(se0 == null) {
                se0 = new dm(0, bj0);
            }
        }
        se0.C = this;
        while(true) {
            while(true) {
            label_16:
                object0 = this.L();
                if(!(object0 instanceof Dg)) {
                    break;
                }
                Dg dg0 = (Dg)object0;
                if(dg0.z) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = xm.z;
                    do {
                        if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, se0)) {
                            return se0;
                        }
                    }
                    while(atomicReferenceFieldUpdater0.get(this) == object0);
                }
                else {
                    Kt kt0 = new Kt();  // initializer: LKp;-><init>()V
                    Kt kt1 = dg0.z ? kt0 : new Wk(kt0);
                    while(!xm.z.compareAndSet(this, dg0, kt1) && xm.z.get(this) == dg0) {
                    }
                }
            }
            if(object0 instanceof Xk) {
                Kt kt2 = ((Xk)object0).f();
                if(kt2 == null) {
                    this.X(((sm)object0));
                }
                else {
                    Se se1 = Lt.z;
                    if(!z || !(object0 instanceof vm)) {
                        throwable2 = null;
                    }
                    else {
                        __monitor_enter(object0);
                        try {
                            throwable2 = ((vm)object0).c();
                            if(throwable2 == null || bj0 instanceof b9 && !((vm)object0).e()) {
                                if(this.r(((Xk)object0), kt2, ((sm)se0))) {
                                    goto label_50;
                                }
                                else {
                                    goto label_48;
                                }
                            }
                            goto label_54;
                        }
                        catch(Throwable throwable1) {
                        }
                        __monitor_exit(object0);
                        throw throwable1;
                    label_48:
                        __monitor_exit(object0);
                        goto label_16;
                    label_50:
                        if(throwable2 == null) {
                            __monitor_exit(object0);
                            return se0;
                        }
                        se1 = se0;
                    label_54:
                        __monitor_exit(object0);
                    }
                    if(throwable2 != null) {
                        if(z1) {
                            bj0.n(throwable2);
                        }
                        return se1;
                    }
                    if(this.r(((Xk)object0), kt2, ((sm)se0))) {
                        return se0;
                    }
                }
                goto label_16;
            }
            else {
                break;
            }
            return Lt.z;
        }
        if(z1) {
            ma ma0 = object0 instanceof ma ? ((ma)object0) : null;
            if(ma0 != null) {
                throwable0 = ma0.a;
            }
            bj0.n(throwable0);
        }
        return Lt.z;
    }

    public boolean Q() {
        return this instanceof B6;
    }

    public final Object R(Qb qb0) {
        PJ pJ0;
        do {
            Object object0 = this.L();
            pJ0 = PJ.a;
            if(!(object0 instanceof Xk)) {
                pl.q(qb0.i());
                return pJ0;
            }
        }
        while(this.Y(object0) < 0);
        U7 u70 = new U7(1, Lk.E0(qb0));
        u70.r();
        u70.x(new Ue(0, this.P(false, true, new dm(2, u70))));
        PJ pJ1 = u70.q();
        Fc fc0 = Fc.z;
        if(pJ1 != fc0) {
            pJ1 = pJ0;
        }
        return pJ1 == fc0 ? pJ1 : pJ0;
    }

    public final Object S(Object object0) {
        Object object1;
        do {
            Throwable throwable0 = null;
            object1 = this.a0(this.L(), object0);
            if(object1 == qJ.t) {
                ma ma0 = object0 instanceof ma ? ((ma)object0) : null;
                if(ma0 != null) {
                    throwable0 = ma0.a;
                }
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + object0, throwable0);
            }
        }
        while(object1 == qJ.v);
        return object1;
    }

    public static b9 T(Kp kp0) {
        while(kp0.p()) {
            Kp kp1 = kp0.g();
            if(kp1 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Kp.A;
                for(kp0 = (Kp)atomicReferenceFieldUpdater0.get(kp0); kp0.p(); kp0 = (Kp)atomicReferenceFieldUpdater0.get(kp0)) {
                }
            }
            else {
                kp0 = kp1;
            }
        }
        do {
            do {
                kp0 = kp0.o();
            }
            while(kp0.p());
            if(kp0 instanceof b9) {
                return (b9)kp0;
            }
        }
        while(!(kp0 instanceof Kt));
        return null;
    }

    public final void U(Kt kt0, Throwable throwable0) {
        Kp kp0 = (Kp)kt0.l();
        oa oa0 = null;
        while(!Jk.j(kp0, kt0)) {
            if(kp0 instanceof qm) {
                sm sm0 = (sm)kp0;
                try {
                    sm0.q(throwable0);
                }
                catch(Throwable throwable1) {
                    if(oa0 == null) {
                        oa0 = new oa("Exception in completion handler " + sm0 + " for " + this, throwable1);  // initializer: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                    }
                    else {
                        Fd.k(oa0, throwable1);
                    }
                }
            }
            kp0 = kp0.o();
        }
        if(oa0 != null) {
            this.N(oa0);
        }
        this.A(throwable0);
    }

    public void V(Object object0) {
    }

    public void W() {
    }

    public final void X(sm sm0) {
        Kt kt0 = new Kt();  // initializer: LKp;-><init>()V
        sm0.getClass();
        Kp.A.lazySet(kt0, sm0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Kp.z;
        atomicReferenceFieldUpdater0.lazySet(kt0, sm0);
        while(sm0.l() == sm0) {
        label_6:
            if(atomicReferenceFieldUpdater0.compareAndSet(sm0, sm0, kt0)) {
                kt0.i(sm0);
                break;
            }
            if(atomicReferenceFieldUpdater0.get(sm0) != sm0) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_6;
        }
        Kp kp0 = sm0.o();
        while(!xm.z.compareAndSet(this, sm0, kp0) && xm.z.get(this) == sm0) {
        }
    }

    public final int Y(Object object0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = xm.z;
        if(object0 instanceof Dg) {
            if(((Dg)object0).z) {
                return 0;
            }
            Dg dg0 = qJ.z;
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, dg0)) {
                    this.W();
                    return 1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
            return -1;
        }
        if(object0 instanceof Wk) {
            Kt kt0 = ((Wk)object0).z;
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, kt0)) {
                    this.W();
                    return 1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
            return -1;
        }
        return 0;
    }

    public static String Z(Object object0) {
        if(object0 instanceof vm) {
            if(((vm)object0).d()) {
                return "Cancelling";
            }
            return ((vm)object0).e() ? "Completing" : "Active";
        }
        if(object0 instanceof Xk) {
            return ((Xk)object0).b() ? "Active" : "New";
        }
        return object0 instanceof ma ? "Cancelled" : "Completed";
    }

    @Override  // om
    public void a(CancellationException cancellationException0) {
        if(cancellationException0 == null) {
            cancellationException0 = new pm("Job was cancelled", null, this);
        }
        this.z(cancellationException0);
    }

    public final Object a0(Object object0, Object object1) {
        Throwable throwable0;
        if(!(object0 instanceof Xk)) {
            return qJ.t;
        }
        if((object0 instanceof Dg || object0 instanceof sm) && !(object0 instanceof b9) && !(object1 instanceof ma)) {
            Yk yk0 = object1 instanceof Xk ? new Yk(((Xk)object1)) : object1;
            do {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = xm.z;
                if(atomicReferenceFieldUpdater0.compareAndSet(this, ((Xk)object0), yk0)) {
                    this.V(object1);
                    this.D(((Xk)object0), object1);
                    return object1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == ((Xk)object0));
            return qJ.v;
        }
        b9 b90 = null;
        Kt kt0 = this.K(((Xk)object0));
        if(kt0 == null) {
            return qJ.v;
        }
        vm vm0 = ((Xk)object0) instanceof vm ? ((vm)(((Xk)object0))) : null;
        if(vm0 == null) {
            vm0 = new vm(kt0, null);
        }
        synchronized(vm0) {
            if(vm0.e()) {
                return qJ.t;
            }
            vm.A.set(vm0, 1);
            if(vm0 != ((Xk)object0)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = xm.z;
                while(!atomicReferenceFieldUpdater1.compareAndSet(this, ((Xk)object0), vm0)) {
                    if(atomicReferenceFieldUpdater1.get(this) != ((Xk)object0)) {
                        return qJ.v;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            boolean z = vm0.d();
            ma ma0 = object1 instanceof ma ? ((ma)object1) : null;
            if(ma0 != null) {
                vm0.a(ma0.a);
            }
            throwable0 = vm0.c();
            if(z) {
                throwable0 = null;
            }
        }
        if(throwable0 != null) {
            this.U(kt0, throwable0);
        }
        b9 b91 = ((Xk)object0) instanceof b9 ? ((b9)(((Xk)object0))) : null;
        if(b91 == null) {
            Kt kt1 = ((Xk)object0).f();
            if(kt1 != null) {
                b90 = xm.T(kt1);
            }
        }
        else {
            b90 = b91;
        }
        if(b90 != null) {
            while(true) {
                um um0 = new um(this, vm0, b90, object1);
                if(ol.C(b90.D, false, um0, 1) != Lt.z) {
                    return qJ.u;
                }
                b90 = xm.T(b90);
                if(b90 == null) {
                    break;
                }
            }
        }
        return this.F(vm0, object1);
    }

    @Override  // om
    public boolean b() {
        Object object0 = this.L();
        return object0 instanceof Xk && ((Xk)object0).b();
    }

    @Override  // xc
    public final vc c(wc wc0) {
        return qJ.I(this, wc0);
    }

    @Override  // vc
    public final wc getKey() {
        return B1.T;
    }

    @Override  // xc
    public final xc m(wc wc0) {
        return qJ.P(this, wc0);
    }

    @Override  // xc
    public final Object p(Object object0, dj dj0) {
        return dj0.k(object0, this);
    }

    @Override  // xc
    public final xc q(xc xc0) {
        return Pr.v(this, xc0);
    }

    // This method was un-flattened
    public final boolean r(Xk xk0, Kt kt0, sm sm0) {
        Kp kp0;
        wm wm0 = new wm(sm0, this, xk0);
        while(true) {
            kp0 = kt0.g();
            if(kp0 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = Kp.A;
                for(kp0 = (Kp)atomicReferenceFieldUpdater0.get(kt0); kp0.p(); kp0 = (Kp)atomicReferenceFieldUpdater0.get(kp0)) {
                }
            }
            Kp.A.lazySet(sm0, kp0);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = Kp.z;
            atomicReferenceFieldUpdater1.lazySet(sm0, kt0);
            wm0.c = kt0;
        label_12:
            if(atomicReferenceFieldUpdater1.compareAndSet(kp0, kt0, wm0)) {
                break;
            }
            if(atomicReferenceFieldUpdater1.get(kp0) != kt0) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_12;
        }
        return wm0.a(kp0) == null;
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + '{' + xm.Z(this.L()) + '}' + '@' + Fd.y(this);
    }

    public void w(Object object0) {
    }

    public void x(Object object0) {
        this.w(object0);
    }

    public final boolean y(Object object0) {
        Object object3;
        Kt kt0;
        yg yg2;
        Throwable throwable3;
        Object object2;
        yg yg1;
        yg yg0 = qJ.t;
        if(this.J()) {
            do {
                Object object1 = this.L();
                if(!(object1 instanceof Xk) || object1 instanceof vm && ((vm)object1).e()) {
                    goto label_8;
                }
                yg1 = this.a0(object1, new ma(this.E(object0), false));
            }
            while(yg1 == qJ.v);
            yg0 = yg1;
            goto label_9;
        label_8:
            yg0 = qJ.t;
        label_9:
            if(yg0 == qJ.u) {
                return true;
            }
        }
        if(yg0 == qJ.t) {
            Throwable throwable0 = null;
            Throwable throwable1 = null;
            while(true) {
                do {
                label_14:
                    object2 = this.L();
                    if(object2 instanceof vm) {
                        synchronized(object2) {
                            ((vm)object2).getClass();
                            if(vm.C.get(((vm)object2)) != qJ.x) {
                                boolean z = ((vm)object2).d();
                                if(object0 != null || !z) {
                                    if(throwable1 == null) {
                                        throwable1 = this.E(object0);
                                    }
                                    ((vm)object2).a(throwable1);
                                }
                                throwable3 = ((vm)object2).c();
                                if(!z) {
                                    goto label_26;
                                }
                                goto label_27;
                            }
                            yg2 = qJ.w;
                            goto label_61;
                        }
                    label_26:
                        throwable0 = throwable3;
                    label_27:
                        if(throwable0 != null) {
                            this.U(((vm)object2).z, throwable0);
                        }
                        yg2 = qJ.t;
                        goto label_61;
                    }
                    if(!(object2 instanceof Xk)) {
                        goto label_60;
                    }
                    if(throwable1 == null) {
                        throwable1 = this.E(object0);
                    }
                    Xk xk0 = (Xk)object2;
                    if(!xk0.b()) {
                        goto label_54;
                    }
                    kt0 = this.K(xk0);
                }
                while(kt0 == null);
                vm vm0 = new vm(kt0, throwable1);
                do {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = xm.z;
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, xk0, vm0)) {
                        this.U(kt0, throwable1);
                        yg2 = qJ.t;
                        goto label_61;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == xk0);
                goto label_14;
            label_54:
                object3 = this.a0(object2, new ma(throwable1, false));
                if(object3 == qJ.t) {
                    throw new IllegalStateException(("Cannot happen in " + object2).toString());
                }
                if(object3 == qJ.v) {
                    goto label_14;
                }
                break;
            }
            yg0 = object3;
            goto label_62;
        label_60:
            yg2 = qJ.w;
        label_61:
            yg0 = yg2;
        }
    label_62:
        if(yg0 != qJ.t && yg0 != qJ.u) {
            if(yg0 != qJ.w) {
                this.w(yg0);
                return true;
            }
            return false;
        }
        return true;
    }

    public void z(CancellationException cancellationException0) {
        this.y(cancellationException0);
    }
}

