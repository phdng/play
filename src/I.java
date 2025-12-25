public final class I extends XF implements dj {
    public int D;
    public final s9 E;
    public final Ix F;

    public I(s9 s90, Ix ix0, Pb pb0) {
        this.E = s90;
        this.F = ix0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new I(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                this.D = 1;
                return this.E.O.a(this.F, this) == fc0 ? fc0 : PJ.a;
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
        return ((I)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

