public final class Ny extends XF implements dj {
    public int D;
    public Object E;
    public final Qy F;
    public final ts G;

    public Ny(Qy qy0, ts ts0, Pb pb0) {
        this.F = qy0;
        this.G = ts0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Ny(this.F, this.G, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                this.D = 1;
                this.F.j(((Ec)this.E), this.G, this);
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
        return ((Ny)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

