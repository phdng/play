public final class Uz extends XF implements dj {
    public Object D;
    public final Vz E;

    public Uz(Vz vz0, Pb pb0) {
        this.E = vz0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new Uz(this.E, pb0);
        pb1.D = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Lk.M0(object0);
        return qJ.O(((Ec)this.D), null, 0, new Tz(this.E, null), 3);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Uz)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

