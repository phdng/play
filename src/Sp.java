public final class Sp extends bn implements bj {
    public final int A;
    public final mH B;

    public Sp(mH mH0, int v) {
        this.A = v;
        this.B = mH0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.A != 0) {
            long v = Ik.N(((tx)object0), false);
            this.B.e(v);
            ((tx)object0).a();
            return PJ.a;
        }
        this.B.c(((Wt)object0).a);
        return PJ.a;
    }
}

