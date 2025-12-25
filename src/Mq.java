public final class Mq extends XF implements dj {
    public int D;
    public final Hr E;
    public final Ws F;

    public Mq(Hr hr0, Ws ws0, Pb pb0) {
        this.E = hr0;
        this.F = ws0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Mq(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                if(!((Boolean)this.F.getValue()).booleanValue()) {
                    this.D = 1;
                    if(Wl.y(5000L, this) == fc0) {
                        return fc0;
                    }
                    goto label_9;
                }
                break;
            }
            case 1: {
                Lk.M0(object0);
            label_9:
                Hr hr0 = this.E;
                bF bF0 = hr0.h;
                if(!((Boolean)bF0.getValue()).booleanValue()) {
                    hr0.f.getClass();
                    hr0.f.i(null, SC.a);
                    bF0.getClass();
                    bF0.i(null, Boolean.TRUE);
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Mq)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

