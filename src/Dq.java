public final class Dq extends XF implements dj {
    public int D;
    public final Ws E;
    public final zM F;
    public final Ws G;
    public final Ws H;

    public Dq(Pb pb0, Ws ws0, Ws ws1, Ws ws2, zM zM0) {
        this.E = ws0;
        this.F = zM0;
        this.G = ws1;
        this.H = ws2;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Dq(pb0, this.E, this.G, this.H, this.F);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                this.E.setValue(Boolean.TRUE);
                this.D = 1;
                if(Wl.y(100L, this) == fc0) {
                    return fc0;
                }
                break;
            }
            case 1: {
                Lk.M0(object0);
                break;
            }
            case 2: {
                Lk.M0(object0);
                return PJ.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Cq cq0 = new Cq(null, this.G, this.H, this.E, this.F);
        this.D = 2;
        return qJ.A0(Le.b, cq0, this) == fc0 ? fc0 : PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Dq)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

