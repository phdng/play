public final class Cs extends XF implements dj {
    public int D;
    public Object E;
    public final Ds F;

    public Cs(Ds ds0, Pb pb0) {
        this.F = ds0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Cs(this.F, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                eG eG0 = (eG)this.E;
                Bs bs0 = new Bs(this.F, null);
                this.D = 1;
                return eG0.D0(bs0, this) == fc0 ? fc0 : PJ.a;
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
        return ((Cs)this.b(((Pb)object1), ((eG)object0))).f(PJ.a);
    }
}

