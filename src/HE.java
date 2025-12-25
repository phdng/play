import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class He extends Je implements Gc, Pb {
    public final yc C;
    public final Qb D;
    public Object E;
    public final Object F;
    public static final AtomicReferenceFieldUpdater G;
    private volatile Object _reusableCancellableContinuation;

    static {
        He.G = AtomicReferenceFieldUpdater.newUpdater(He.class, Object.class, "_reusableCancellableContinuation");
    }

    public He(yc yc0, Qb qb0) {
        super(-1);
        this.C = yc0;
        this.D = qb0;
        this.E = Fd.d;
        this.F = qb0.i().p(0, zC.K);
    }

    @Override  // Je
    public final void b(Object object0, CancellationException cancellationException0) {
        if(object0 instanceof na) {
            ((na)object0).b.n(cancellationException0);
        }
    }

    @Override  // Je
    public final Pb c() {
        return this;
    }

    @Override  // Gc
    public final Gc g() {
        return this.D == null ? null : this.D;
    }

    @Override  // Je
    public final Object h() {
        Object object0 = this.E;
        this.E = Fd.d;
        return object0;
    }

    @Override  // Pb
    public final xc i() {
        return this.D.i();
    }

    @Override  // Pb
    public final void l(Object object0) {
        Qb qb0 = this.D;
        xc xc0 = qb0.i();
        Throwable throwable0 = Ez.a(object0);
        ma ma0 = throwable0 == null ? object0 : new ma(throwable0, false);
        yc yc0 = this.C;
        if(yc0.h()) {
            this.E = ma0;
            this.B = 0;
            yc0.g(xc0, this);
            return;
        }
        eh eh0 = HI.a();
        if(eh0.o()) {
            this.E = ma0;
            this.B = 0;
            eh0.j(this);
            return;
        }
        eh0.l(true);
        try {
            xc xc1 = qb0.i();
            Object object1 = qJ.y0(xc1, this.F);
            try {
                qb0.l(object0);
            }
            finally {
                qJ.i0(xc1, object1);
            }
            while(eh0.s()) {
            }
        }
        catch(Throwable throwable1) {
            this.f(throwable1, null);
        }
        finally {
            eh0.i(true);
        }
    }

    @Override
    public final String toString() {
        return "DispatchedContinuation[" + this.C + ", " + Fd.N(this.D) + ']';
    }
}

