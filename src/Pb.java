public final class PB extends XF implements dj {
    public SB D;
    public Zy E;
    public long F;
    public int G;
    public Object H;
    public final SB I;
    public final Zy J;
    public final long K;

    public PB(SB sB0, Zy zy0, long v, Pb pb0) {
        this.I = sB0;
        this.J = zy0;
        this.K = v;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new PB(this.I, this.J, this.K, pb0);
        pb1.H = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        SB sB1;
        long v1;
        Zy zy0;
        SB sB0;
        Fc fc0 = Fc.z;
        Xu xu0 = Xu.A;
        switch(this.G) {
            case 0: {
                Lk.M0(object0);
                sB0 = this.I;
                OB oB0 = new OB(sB0, new N2(sB0, 18, ((xB)this.H)));
                Pd pd0 = sB0.e;
                zy0 = this.J;
                long v = zy0.z;
                float f = sB0.b == xu0 ? sK.b(this.K) : sK.c(this.K);
                if(sB0.d) {
                    f *= -1.0f;
                }
                this.H = sB0;
                this.D = sB0;
                this.E = zy0;
                this.F = v;
                this.G = 1;
                pd0.getClass();
                Od od0 = new Od(f, pd0, oB0, null);
                object0 = qJ.A0(pd0.b, od0, this);
                if(object0 == fc0) {
                    return fc0;
                }
                v1 = v;
                sB1 = sB0;
                break;
            }
            case 1: {
                v1 = this.F;
                zy0 = this.E;
                sB0 = this.D;
                sB1 = (SB)this.H;
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        float f1 = ((Number)object0).floatValue();
        if(sB1.d) {
            f1 *= -1.0f;
        }
        zy0.z = sB0.b == xu0 ? sK.a(v1, f1, 0.0f, 2) : sK.a(v1, 0.0f, f1, 1);
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((PB)this.b(((Pb)object1), ((xB)object0))).f(PJ.a);
    }
}

