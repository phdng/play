public final class Qp extends XF implements dj {
    public int D;
    public final eG E;
    public final mH F;

    public Qp(eG eG0, mH mH0, Pb pb0) {
        this.E = eG0;
        this.F = mH0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Qp(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                this.D = 1;
                Sp sp0 = new Sp(this.F, 0);
                Tp tp0 = new Tp(this.F, 0);
                Tp tp1 = new Tp(this.F, 1);
                tf tf0 = new tf(sp0, new O(4, this.F), tp1, tp0, null);
                PJ pJ1 = Lm.v(this.E, tf0, this);
                if(pJ1 != fc0) {
                    pJ1 = pJ0;
                }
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
        return ((Qp)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

