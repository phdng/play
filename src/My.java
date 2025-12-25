public final class My extends XF implements dj {
    public Object D;

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new My(2, pb0);  // initializer: LXF;-><init>(ILPb;)V
        pb1.D = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Lk.M0(object0);
        return ((Ly)this.D) == Ly.z;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((My)this.b(((Pb)object1), ((Ly)object0))).f(PJ.a);
    }
}

