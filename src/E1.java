public final class E1 extends bn implements bj {
    public final ek A;
    public final float B;
    public final int C;
    public final int D;
    public final int E;
    public final Sw F;
    public final int G;

    public E1(ek ek0, float f, int v, int v1, int v2, Sw sw0, int v3) {
        this.A = ek0;
        this.B = f;
        this.C = v;
        this.D = v1;
        this.E = v2;
        this.F = sw0;
        this.G = v3;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        int v2;
        Sw sw0 = this.F;
        ek ek0 = this.A;
        int v = this.E;
        int v1 = this.C;
        float f = this.B;
        if(ek0 == null) {
            v2 = ff.a(f, NaNf) ? this.D - v - sw0.z : v1;
        }
        else {
            v2 = 0;
        }
        if(ek0 == null) {
            v1 = 0;
        }
        else if(ff.a(f, NaNf)) {
            v1 = this.G - v - sw0.A;
        }
        Zp.f(((Zp)object0), sw0, v2, v1);
        return PJ.a;
    }
}

