public final class Dv extends is implements qn {
    public Bv M;

    @Override  // qn
    public final Vr b(Wr wr0, Rr rr0, long v) {
        if(Float.compare(this.M.a(wr0.getLayoutDirection()), 0.0f) < 0 || Float.compare(this.M.d(), 0.0f) < 0 || Float.compare(this.M.b(wr0.getLayoutDirection()), 0.0f) < 0 || Float.compare(this.M.c(), 0.0f) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int v1 = wr0.g(this.M.a(wr0.getLayoutDirection()));
        int v2 = wr0.g(this.M.b(wr0.getLayoutDirection())) + v1;
        int v3 = wr0.g(this.M.d());
        int v4 = wr0.g(this.M.c()) + v3;
        Sw sw0 = rr0.b(Fd.G(v, -v2, -v4));
        int v5 = Fd.o(v, sw0.z + v2);
        int v6 = Fd.n(v, sw0.A + v4);
        d4 d40 = new d4(sw0, wr0, this, 13);
        return wr0.T(v5, v6, Kg.z, d40);
    }
}

