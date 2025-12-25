public final class G1 extends is implements qn {
    public ek M;
    public float N;
    public float O;

    @Override  // qn
    public final Vr b(Wr wr0, Rr rr0, long v) {
        ek ek0 = this.M;
        float f = this.N;
        float f1 = this.O;
        Sw sw0 = rr0.b((ek0 == null ? xb.a(v, 0, 0, 0, 0, 14) : xb.a(v, 0, 0, 0, 0, 11)));
        int v1 = sw0.V(ek0);
        if(v1 == 0x80000000) {
            v1 = 0;
        }
        int v2 = ek0 == null ? sw0.z : sw0.A;
        int v3 = (ek0 == null ? xb.h(v) : xb.g(v)) - v2;
        int v4 = Lk.m0((ff.a(f, NaNf) ? 0 : wr0.g(f)) - v1, 0, v3);
        int v5 = Lk.m0((ff.a(f1, NaNf) ? 0 : wr0.g(f1)) - v2 + v1, 0, v3 - v4);
        int v6 = ek0 == null ? Math.max(sw0.z + v4 + v5, xb.j(v)) : sw0.z;
        int v7 = ek0 == null ? sw0.A : Math.max(sw0.A + v4 + v5, xb.i(v));
        E1 e10 = new E1(ek0, f, v4, v6, v5, sw0, v7);
        return wr0.T(v6, v7, Kg.z, e10);
    }
}

