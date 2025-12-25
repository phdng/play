public final class RB extends XF implements dj {
    public long D;
    public int E;
    public long F;
    public final SB G;

    public RB(SB sB0, Pb pb0) {
        this.G = sB0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new RB(this.G, pb0);
        pb1.F = ((sK)object0).a;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        long v4;
        Object object2;
        Object object1;
        long v2;
        Fc fc0 = Fc.z;
        SB sB0 = this.G;
        switch(this.E) {
            case 0: {
                Lk.M0(object0);
                v2 = this.F;
                this.F = v2;
                this.E = 1;
                object1 = sB0.f.d(v2, this);
                if(object1 == fc0) {
                    return fc0;
                }
                goto label_18;
            }
            case 1: {
                v2 = this.F;
                Lk.M0(object0);
                object1 = object0;
            label_18:
                long v3 = sK.d(v2, ((sK)object1).a);
                this.F = v2;
                this.D = v3;
                this.E = 2;
                object2 = sB0.b(v3, this);
                if(object2 == fc0) {
                    return fc0;
                }
                v4 = v3;
                break;
            }
            case 2: {
                v4 = this.D;
                v2 = this.F;
                Lk.M0(object0);
                object2 = object0;
                break;
            }
            case 3: {
                long v = this.D;
                long v1 = this.F;
                Lk.M0(object0);
                return new sK(sK.d(v1, sK.d(v, ((sK)object0).a)));
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        long v5 = ((sK)object2).a;
        X4 x40 = sB0.f;
        long v6 = sK.d(v4, v5);
        this.F = v2;
        this.D = v5;
        this.E = 3;
        Object object3 = x40.c(v6, v5, this);
        return object3 == fc0 ? fc0 : new sK(sK.d(v2, sK.d(v5, ((sK)object3).a)));
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((RB)this.b(((Pb)object1), new sK(((sK)object0).a))).f(PJ.a);
    }
}

