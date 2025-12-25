public abstract class Q extends xm implements Ec, Pb {
    public final xc B;

    public Q(xc xc0, boolean z) {
        super(z);
        this.O(((om)xc0.c(B1.T)));
        this.B = xc0.q(this);
    }

    @Override  // xm
    public final String B() {
        return this.getClass().getSimpleName() + " was cancelled";
    }

    @Override  // xm
    public final void N(oa oa0) {
        Wl.D(this.B, oa0);
    }

    @Override  // xm
    public final void V(Object object0) {
        if(object0 instanceof ma) {
            boolean z = ma.b.get(((ma)object0)) != 0;
            this.b0(((ma)object0).a, z);
            return;
        }
        this.c0(object0);
    }

    public void b0(Throwable throwable0, boolean z) {
    }

    public void c0(Object object0) {
    }

    public final void d0(int v, Q q0, dj dj0) {
        Object object1;
        switch(C4.v(v)) {
            case 0: {
                Wl.S(dj0, q0, this);
                return;
            }
            case 1: {
                break;
            }
            case 2: {
                Lk.E0(Lk.r0(q0, this, dj0)).l(PJ.a);
                return;
            }
            case 3: {
                try {
                    Object object0 = qJ.y0(this.B, null);
                    try {
                        qJ.o(2, dj0);
                        object1 = dj0.k(q0, this);
                    }
                    finally {
                        qJ.i0(this.B, object0);
                    }
                }
                catch(Throwable throwable0) {
                    this.l(new Dz(throwable0));
                    return;
                }
                if(object1 != Fc.z) {
                    this.l(object1);
                    return;
                }
                break;
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
    }

    @Override  // Pb
    public final xc i() {
        return this.B;
    }

    @Override  // Ec
    public final xc k() {
        return this.B;
    }

    @Override  // Pb
    public final void l(Object object0) {
        Throwable throwable0 = Ez.a(object0);
        if(throwable0 != null) {
            object0 = new ma(throwable0, false);
        }
        Object object1 = this.S(object0);
        if(object1 == qJ.u) {
            return;
        }
        this.x(object1);
    }
}

