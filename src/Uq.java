public final class Uq extends XF implements dj {
    public int D;
    public final ND E;
    public final String F;

    public Uq(ND nD0, String s, Pb pb0) {
        this.E = nD0;
        this.F = s;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Uq(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                ND nD0 = this.E;
                KD kD0 = nD0.a();
                if(kD0 != null) {
                    kD0.a();
                }
                this.D = 1;
                return ND.c(nD0, "Scope approved: " + this.F, this) == fc0 ? fc0 : PJ.a;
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
        return ((Uq)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

