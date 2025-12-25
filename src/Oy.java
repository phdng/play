import java.util.List;

public final class Oy extends XF implements dj {
    public l1 D;
    public int E;
    public Object F;
    public final Ry G;
    public final Qy H;
    public final ts I;

    public Oy(Ry ry0, Qy qy0, ts ts0, Pb pb0) {
        this.G = ry0;
        this.H = qy0;
        this.I = ts0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Oy(this.G, this.H, this.I, pb0);
        pb1.F = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        List list0;
        Throwable throwable0;
        l1 l11;
        Throwable throwable2;
        om om1;
        Fc fc0 = Fc.z;
        switch(this.E) {
            case 0: {
                Lk.M0(object0);
                om om0 = pl.v(((Ec)this.F).k());
                Ry ry0 = this.G;
                synchronized(ry0.b) {
                    throwable0 = ry0.d;
                    if(throwable0 == null) {
                        if(((Ly)ry0.r.getValue()).compareTo(Ly.A) <= 0) {
                            throw new IllegalStateException("Recomposer shut down");
                        }
                        if(ry0.c != null) {
                            throw new IllegalStateException("Recomposer already running");
                        }
                        ry0.c = om0;
                        ry0.s();
                        O o0 = new O(5, this.G);
                        gE.f(mC.F);
                        synchronized(gE.b) {
                            gE.g = F9.X(((List)gE.g), o0);
                        }
                        l1 l10 = new l1(o0);
                        Qm qm0 = this.G.u;
                        do {
                            bF bF0 = Ry.v;
                            Mw mw0 = (Mw)bF0.getValue();
                            Lw lw0 = (Lw)mw0;
                            yw yw0 = lw0.B;
                            if(!yw0.containsKey(qm0)) {
                                B1 b10 = B1.R;
                                if(lw0.isEmpty()) {
                                    lw0 = new Lw(qm0, qm0, yw0.c(qm0, new wp(b10, b10)));
                                }
                                else {
                                    wp wp0 = new wp(((wp)yw0.get(lw0.A)).a, qm0);
                                    yw yw1 = yw0.c(lw0.A, wp0).c(qm0, new wp(lw0.A, b10));
                                    lw0 = new Lw(lw0.z, qm0, yw1);
                                }
                            }
                            if(mw0 == lw0) {
                                break;
                            }
                            yg yg0 = Wl.g;
                            if(mw0 == null) {
                                mw0 = yg0;
                            }
                        }
                        while(!bF0.i(mw0, lw0));
                        try {
                            synchronized(this.G.b) {
                                list0 = this.G.v();
                            }
                            int v3 = list0.size();
                            for(int v4 = 0; v4 < v3; ++v4) {
                                ((hb)list0.get(v4)).q();
                            }
                            Ny ny0 = new Ny(this.H, this.I, null);
                            this.F = om0;
                            this.D = l10;
                            this.E = 1;
                            if(Lm.B(ny0, this) == fc0) {
                                return fc0;
                            }
                        }
                        catch(Throwable throwable1) {
                            om1 = om0;
                            throwable2 = throwable1;
                            l11 = l10;
                            goto label_83;
                        }
                        om1 = om0;
                        l11 = l10;
                        break;
                    }
                }
                throw throwable0;
            }
            case 1: {
                l11 = this.D;
                om1 = (om)this.F;
                try {
                    Lk.M0(object0);
                    break;
                }
                catch(Throwable throwable2) {
                }
            label_83:
                l11.a();
                Ry ry1 = this.G;
                synchronized(ry1.b) {
                    if(ry1.c == om1) {
                        ry1.c = null;
                    }
                    ry1.s();
                }
                Qm.f(this.G.u);
                throw throwable2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        l11.a();
        Ry ry2 = this.G;
        synchronized(ry2.b) {
            if(ry2.c == om1) {
                ry2.c = null;
            }
            ry2.s();
        }
        Qm.f(this.G.u);
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Oy)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

