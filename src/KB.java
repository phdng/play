public final class Kb extends is implements gn {
    public Xu M;
    public LB N;
    public boolean O;
    public g7 P;
    public final U6 Q;
    public in R;
    public in S;
    public Vy T;
    public boolean U;
    public long V;
    public boolean W;
    public final YJ X;

    public Kb(Xu xu0, LB lB0, boolean z, g7 g70) {
        this.M = xu0;
        this.N = lB0;
        this.O = z;
        this.P = g70;
        this.Q = new U6(0);
        this.V = 0L;
        this.X = new YJ(((QE)((r1)this.P).A));
    }

    public static final float D0(Kb kb0) {
        int v4;
        Vy vy1;
        if(!Pl.a(kb0.V, 0L)) {
            bt bt0 = kb0.Q.a;
            int v = bt0.B;
            Vy vy0 = null;
            if(v > 0) {
                int v1 = v - 1;
                Object[] arr_object = bt0.z;
                vy1 = null;
                do {
                    Vy vy2 = (Vy)((Hb)arr_object[v1]).a.c();
                    if(vy2 != null) {
                        long v2 = Jk.d(vy2.c(), vy2.b());
                        long v3 = pl.S(kb0.V);
                        switch(kb0.M.ordinal()) {
                            case 0: {
                                v4 = Float.compare(xD.b(v2), xD.b(v3));
                                break;
                            }
                            case 1: {
                                v4 = Float.compare(xD.d(v2), xD.d(v3));
                                break;
                            }
                            default: {
                                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                            }
                        }
                        if(v4 <= 0) {
                            vy1 = vy2;
                            goto label_23;
                        }
                        if(vy1 != null) {
                            break;
                        }
                        vy1 = vy2;
                        break;
                    }
                label_23:
                    --v1;
                }
                while(v1 >= 0);
            }
            else {
                vy1 = null;
            }
            if(vy1 != null) {
                goto label_32;
            }
            if(kb0.U) {
                vy0 = kb0.E0();
            }
            if(vy0 != null) {
                vy1 = vy0;
            label_32:
                long v5 = pl.S(kb0.V);
                switch(kb0.M.ordinal()) {
                    case 0: {
                        g7 g70 = kb0.P;
                        float f = xD.b(v5);
                        return ((r1)g70).h(vy1.b, vy1.d - vy1.b, f);
                    }
                    case 1: {
                        g7 g71 = kb0.P;
                        float f1 = xD.d(v5);
                        return ((r1)g71).h(vy1.a, vy1.c - vy1.a, f1);
                    }
                    default: {
                        throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                    }
                }
            }
        }
        return 0.0f;
    }

    public final Vy E0() {
        in in0 = this.R;
        if(in0 != null) {
            if(!in0.o()) {
                in0 = null;
            }
            if(in0 != null) {
                in in1 = this.S;
                if(in1 != null) {
                    if(!in1.o()) {
                        in1 = null;
                    }
                    return in1 == null ? null : in0.v(in1, false);
                }
            }
        }
        return null;
    }

    public final boolean F0(Vy vy0, long v) {
        long v1 = this.H0(vy0, v);
        return Math.abs(Wt.d(v1)) <= 0.5f && Math.abs(Wt.e(v1)) <= 0.5f;
    }

    public final void G0() {
        if(this.W) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        qJ.O(this.s0(), null, 4, new Jb(this, null), 1);
    }

    public final long H0(Vy vy0, long v) {
        long v1 = pl.S(v);
        switch(this.M.ordinal()) {
            case 0: {
                g7 g70 = this.P;
                float f = xD.b(v1);
                return pl.d(0.0f, ((r1)g70).h(vy0.b, vy0.d - vy0.b, f));
            }
            case 1: {
                g7 g71 = this.P;
                float f1 = xD.d(v1);
                return pl.d(((r1)g71).h(vy0.a, vy0.c - vy0.a, f1), 0.0f);
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
    }

    @Override  // gn
    public final void u(in in0) {
        this.R = in0;
    }

    @Override  // gn
    public final void z(long v) {
        int v2;
        long v1 = this.V;
        this.V = v;
        switch(this.M.ordinal()) {
            case 0: {
                v2 = Jk.n(((int)(v & 0xFFFFFFFFL)), ((int)(0xFFFFFFFFL & v1)));
                break;
            }
            case 1: {
                v2 = Jk.n(((int)(v >> 0x20)), ((int)(v1 >> 0x20)));
                break;
            }
            default: {
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
        }
        if(v2 >= 0) {
            return;
        }
        Vy vy0 = this.E0();
        if(vy0 != null) {
            if(!this.W && !this.U && this.F0((this.T == null ? vy0 : this.T), v1) && !this.F0(vy0, v)) {
                this.U = true;
                this.G0();
            }
            this.T = vy0;
        }
    }
}

