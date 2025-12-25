public final class Rz extends XF implements dj {
    public int D;
    public final Vz E;

    public Rz(Vz vz0, Pb pb0) {
        this.E = vz0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Rz(this.E, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                oJ oJ0 = qJ.u0(0xE1, 2, eg.b);
                this.D = 1;
                return p4.b(this.E.i, new Float(1.0f), oJ0, this) == fc0 ? fc0 : PJ.a;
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
        return ((Rz)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

