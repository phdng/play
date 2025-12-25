public final class E8 extends XF implements dj {
    public int D;
    public final I8 E;
    public final Th F;
    public final Object G;

    public E8(I8 i80, Th th0, Object object0, Pb pb0) {
        this.E = i80;
        this.F = th0;
        this.G = object0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new E8(this.E, this.F, this.G, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                this.D = 1;
                return ((ej)this.E.D).j(this.F, this.G, this) == fc0 ? fc0 : PJ.a;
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
        return ((E8)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

