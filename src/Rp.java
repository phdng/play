public final class Rp extends XF implements dj {
    public Object D;
    public final eG E;
    public final mH F;

    public Rp(eG eG0, mH mH0, Pb pb0) {
        this.E = eG0;
        this.F = mH0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Rp(this.E, this.F, pb0);
        pb1.D = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Lk.M0(object0);
        Ec ec0 = (Ec)this.D;
        qJ.O(ec0, null, 4, new Pp(this.E, this.F, null), 1);
        return qJ.O(ec0, null, 4, new Qp(this.E, this.F, null), 1);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Rp)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

