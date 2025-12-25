public final class Ef extends XF implements dj {
    public int D;
    public Object E;
    public final Ff F;
    public final b0 G;

    public Ef(Ff ff0, b0 b00, Pb pb0) {
        this.F = ff0;
        this.G = b00;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Ef(this.F, this.G, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                this.F.d0 = (zf)this.E;
                this.D = 1;
                return this.G.k(this.F.e0, this) == fc0 ? fc0 : PJ.a;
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
        return ((Ef)this.b(((Pb)object1), ((zf)object0))).f(PJ.a);
    }
}

