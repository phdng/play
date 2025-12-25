public final class J extends XF implements dj {
    public int D;
    public final s9 E;
    public final Ix F;

    public J(s9 s90, Ix ix0, Pb pb0) {
        this.E = s90;
        this.F = ix0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new J(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                Ns ns0 = this.E.O;
                Jx jx0 = new Jx(this.F);
                this.D = 1;
                return ns0.a(jx0, this) == fc0 ? fc0 : PJ.a;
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
        return ((J)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

