public final class Jo extends XF implements dj {
    public int D;
    public final Ko E;

    public Jo(Ko ko0, Pb pb0) {
        this.E = ko0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Jo(this.E, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                H4 h40 = this.E.y;
                QE qE0 = qJ.n0(400.0f, new Float(0.5f), 1);
                this.D = 1;
                return cl.m(h40, new Float(0.0f), qE0, this) == fc0 ? fc0 : PJ.a;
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
        return ((Jo)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

