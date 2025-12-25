public final class L extends XF implements dj {
    public int D;
    public Object E;
    public final u9 F;

    public L(u9 u90, Pb pb0) {
        this.F = u90;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new L(this.F, pb0);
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
                eG eG0 = (eG)this.E;
                this.D = 1;
                this.F.getClass();
                long v = ((long)(((int)(eG0.S & 0xFFFFFFFFL)) / 2)) & 0xFFFFFFFFL | ((long)(((int)(eG0.S >> 0x20)) / 2)) << 0x20;
                this.F.R.c = pl.d(((int)(v >> 0x20)), ((int)(v & 0xFFFFFFFFL)));
                PJ pJ1 = Lm.B(new DG(eG0, new t9(this.F, null), new H1(5, this.F), new Gx(eG0), null), this);
                if(pJ1 != fc0) {
                    pJ1 = pJ0;
                }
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
        return ((L)this.b(((Pb)object1), ((eG)object0))).f(PJ.a);
    }
}

