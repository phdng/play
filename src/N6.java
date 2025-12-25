public final class N6 extends bn implements bj {
    public final Sw A;
    public final Rr B;
    public final Wr C;
    public final int D;
    public final int E;
    public final P6 F;

    public N6(Sw sw0, Rr rr0, Wr wr0, int v, int v1, P6 p60) {
        this.A = sw0;
        this.B = rr0;
        this.C = wr0;
        this.D = v;
        this.E = v1;
        this.F = p60;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        jn jn0 = this.C.getLayoutDirection();
        M6.b(((Zp)object0), this.A, this.B, jn0, this.D, this.E, this.F.a);
        return PJ.a;
    }
}

