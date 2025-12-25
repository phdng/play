public final class C3 extends XF implements dj {
    public int D;
    public Object E;
    public final Bx F;

    public C3(Bx bx0, Pb pb0) {
        this.F = bx0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new C3(this.F, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Ec ec0;
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                ec0 = (Ec)this.E;
                goto label_14;
            }
            case 1: {
                ec0 = (Ec)this.E;
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            Bx bx0 = this.F;
            int v = bx0.U[0];
            int v1 = bx0.U[1];
            bx0.H.getLocationOnScreen(bx0.U);
            if(v != bx0.U[0] || v1 != bx0.U[1]) {
                bx0.j();
            }
        label_14:
            if(!Lm.M(ec0)) {
                return PJ.a;
            }
            g2 g20 = g2.E;
            this.E = ec0;
            this.D = 1;
            xc xc0 = this.A;
            if(xc0.c(B1.S) != null) {
                throw new ClassCastException();
            }
        }
        while(cl.D(xc0).d(g20, this) != fc0);
        return fc0;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((C3)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

