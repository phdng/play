public final class Ga extends XF implements dj {
    public final Hr D;
    public final boolean E;

    public Ga(Hr hr0, boolean z, Pb pb0) {
        this.D = hr0;
        this.E = z;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Ga(this.D, this.E, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Lk.M0(object0);
        this.D.p.getClass();
        this.D.p.i(null, Boolean.valueOf(this.E));
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((Ga)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
        return PJ.a;
    }
}

