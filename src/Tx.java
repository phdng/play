import java.util.concurrent.CancellationException;

public final class Tx extends Q implements Ux, y8 {
    public final o7 C;

    public Tx(xc xc0, o7 o70) {
        super(xc0, true);
        this.C = o70;
    }

    @Override  // xm, Iy
    public final void a(CancellationException cancellationException0) {
        Object object0 = this.L();
        if(!(object0 instanceof ma) && (!(object0 instanceof vm) || !((vm)object0).d())) {
            if(cancellationException0 == null) {
                cancellationException0 = new pm(this.B(), null, this);
            }
            this.z(cancellationException0);
        }
    }

    @Override  // Q
    public final void b0(Throwable throwable0, boolean z) {
        if(!this.C.g(throwable0, false) && !z) {
            Wl.D(this.B, throwable0);
        }
    }

    @Override  // Q
    public final void c0(Object object0) {
        PJ pJ0 = (PJ)object0;
        this.C.g(null, false);
    }

    @Override  // JC
    public final Object f(Pb pb0, Object object0) {
        return this.C.f(pb0, object0);
    }

    @Override  // Iy
    public final Object h() {
        return this.C.h();
    }

    @Override  // Iy
    public final n7 iterator() {
        this.C.getClass();
        return new n7(this.C);
    }

    @Override  // JC
    public final Object j(Object object0) {
        return this.C.j(object0);
    }

    @Override  // Iy
    public final Object o(Pb pb0) {
        return this.C.o(pb0);
    }

    @Override  // xm
    public final void z(CancellationException cancellationException0) {
        this.C.g(cancellationException0, true);
        this.y(cancellationException0);
    }
}

