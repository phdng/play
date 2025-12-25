public final class Ib extends XF implements dj {
    public int D;
    public Object E;
    public final Kb F;
    public final om G;

    public Ib(Kb kb0, om om0, Pb pb0) {
        this.F = kb0;
        this.G = om0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Ib(this.F, this.G, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                xB xB0 = (xB)this.E;
                this.F.X.e = Kb.D0(this.F);
                d4 d40 = new d4(this.F, xB0, this.G, 2);
                K k0 = new K(8, this.F);
                this.D = 1;
                return this.F.X.a(d40, k0, this) == fc0 ? fc0 : PJ.a;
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
        return ((Ib)this.b(((Pb)object1), ((xB)object0))).f(PJ.a);
    }
}

