public final class Av extends is implements qn {
    public float M;
    public float N;
    public float O;
    public float P;
    public boolean Q;

    @Override  // qn
    public final Vr b(Wr wr0, Rr rr0, long v) {
        int v1 = wr0.g(this.M);
        int v2 = wr0.g(this.O) + v1;
        int v3 = wr0.g(this.N);
        int v4 = wr0.g(this.P) + v3;
        Sw sw0 = rr0.b(Fd.G(v, -v2, -v4));
        int v5 = Fd.o(v, sw0.z + v2);
        int v6 = Fd.n(v, sw0.A + v4);
        d4 d40 = new d4(this, sw0, wr0, 12);
        return wr0.T(v5, v6, Kg.z, d40);
    }
}

