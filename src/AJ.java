import java.util.List;

public final class Aj extends Vs {
    public Aj(int v, eE eE0) {
        bj bj0;
        synchronized(gE.b) {
            Object object1 = gE.h;
            bj0 = (bj)(((List)object1).size() == 1 ? ((List)object1).get(0) : null);
            if(bj0 == null) {
                bj0 = new yj(0, object1);
            }
        }
        super(v, eE0, null, bj0);
    }

    @Override  // Vs
    public final Vs A(bj bj0, bj bj1) {
        return (Vs)(((ZD)gE.f(new fE(0, new zj(bj0, bj1, 0)))));
    }

    @Override  // Vs
    public final void c() {
        synchronized(gE.b) {
            int v1 = this.d;
            if(v1 >= 0) {
                gE.t(v1);
                this.d = -1;
            }
        }
    }

    @Override  // Vs
    public final void k() {
        qJ.x0();
        throw null;
    }

    @Override  // Vs
    public final void l() {
        qJ.x0();
        throw null;
    }

    @Override  // Vs
    public final void m() {
        gE.a();
    }

    @Override  // Vs
    public final ZD t(bj bj0) {
        return (ZD)gE.f(new fE(0, new Tg(2, bj0)));
    }

    @Override  // Vs
    public final Jk v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}

