public final class Pp extends XF implements dj {
    public int D;
    public final eG E;
    public final mH F;

    public Pp(eG eG0, mH mH0, Pb pb0) {
        this.E = eG0;
        this.F = mH0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Pp(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                this.D = 1;
                Up up0 = new Up(this.F, null);
                PJ pJ1 = Lm.v(this.E, up0, this);
                if(pJ1 != fc0) {
                    pJ1 = pJ0;
                }
                return pJ1 == fc0 ? fc0 : pJ0;
            }
            case 1: {
                Lk.M0(object0);
                return pJ0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Pp)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

