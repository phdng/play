public final class Dr extends XF implements dj {
    public int D;
    public final Ws E;
    public final Ws F;

    public Dr(Ws ws0, Ws ws1, Pb pb0) {
        this.E = ws0;
        this.F = ws1;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Dr(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        Ws ws0 = this.F;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                if(!((Boolean)this.E.getValue()).booleanValue()) {
                    ws0.setValue(Boolean.FALSE);
                    return PJ.a;
                }
                this.D = 1;
                if(Wl.y(50L, this) == fc0) {
                    return fc0;
                }
                break;
            }
            case 1: {
                Lk.M0(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ws0.setValue(Boolean.TRUE);
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Dr)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

