public final class B8 extends XF implements dj {
    public int D;
    public Object E;
    public final C8 F;

    public B8(C8 c80, Pb pb0) {
        this.F = c80;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new B8(this.F, pb0);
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
                return this.F.e(((Th)this.E), this) == fc0 ? fc0 : PJ.a;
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
        return ((B8)this.b(((Pb)object1), ((Th)object0))).f(PJ.a);
    }
}

