public final class As extends XF implements dj {
    public int D;
    public final SB E;
    public final long F;

    public As(SB sB0, long v, Pb pb0) {
        this.E = sB0;
        this.F = v;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new As(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                LB lB0 = this.E.a;
                zs zs0 = new zs(this.E, this.F, null);
                this.D = 1;
                return lB0.e(dt.A, zs0, this) == fc0 ? fc0 : PJ.a;
            }
            case 1: {
                Lk.M0(object0);
                return PJ.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((As)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

