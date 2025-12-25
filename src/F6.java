public final class F6 extends bn implements bj {
    public final boolean A;
    public final GE B;
    public final long C;
    public final float D;
    public final float E;
    public final long F;
    public final long G;
    public final CF H;

    public F6(boolean z, GE gE0, long v, float f, float f1, long v1, long v2, CF cF0) {
        this.A = z;
        this.B = gE0;
        this.C = v;
        this.D = f;
        this.E = f1;
        this.F = v1;
        this.G = v2;
        this.H = cF0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        ((xn)object0).b();
        if(this.A) {
            Mf.Z(((xn)object0), this.B, 0L, 0L, this.C, null, 0xF6);
            return PJ.a;
        }
        long v = this.C;
        float f = this.D;
        if(tc.b(v) < f) {
            float f1 = xD.d(((xn)object0).z.d());
            float f2 = xD.b(((xn)object0).z.d());
            long v1 = ((xn)object0).z.A.q();
            ((xn)object0).z.A.o().f();
            ((G7)((r1)((xn)object0).z.A.A).A).o().o(this.E, this.E, f1 - this.E, f2 - this.E, 0);
            Mf.Z(((xn)object0), this.B, 0L, 0L, this.C, null, 0xF6);
            ((xn)object0).z.A.o().b();
            ((xn)object0).z.A.u(v1);
            return PJ.a;
        }
        long v2 = Pr.A(v, f);
        Mf.Z(((xn)object0), this.B, this.F, this.G, v2, this.H, 0xD0);
        return PJ.a;
    }
}

