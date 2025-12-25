public final class Mz extends XF implements dj {
    public int D;
    public Object E;
    public final Ns F;
    public final E G;

    public Mz(Ns ns0, E e0, Pb pb0) {
        this.F = ns0;
        this.G = e0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Mz(this.F, this.G, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                Zh zh0 = new Zh(this.G, ((Ec)this.E), 1);
                this.D = 1;
                jD.k(this.F.a, zh0, this);
                return fc0;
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
        return ((Mz)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

