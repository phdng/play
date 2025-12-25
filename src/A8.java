public final class A8 extends XF implements dj {
    public int D;
    public Object E;
    public final C8 F;

    public A8(C8 c80, Pb pb0) {
        this.F = c80;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new A8(this.F, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        PJ pJ0 = PJ.a;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                Ux ux0 = (Ux)this.E;
                this.D = 1;
                this.F.getClass();
                KC kC0 = new KC(ux0);
                PJ pJ1 = this.F.e(kC0, this);
                if(pJ1 != fc0) {
                    pJ1 = pJ0;
                }
                return pJ1 == fc0 ? fc0 : pJ0;
            }
            case 1: {
                Lk.M0(object0);
                return pJ0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((A8)this.b(((Pb)object1), ((Ux)object0))).f(PJ.a);
    }
}

