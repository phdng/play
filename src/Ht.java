public final class Ht extends bn implements Zi {
    public final Jt A;
    public final is B;
    public final Qm C;
    public final long D;
    public final bk E;
    public final boolean F;
    public final boolean G;

    public Ht(Jt jt0, is is0, Qm qm0, long v, bk bk0, boolean z, boolean z1) {
        this.A = jt0;
        this.B = is0;
        this.C = qm0;
        this.D = v;
        this.E = bk0;
        this.F = z;
        this.G = z1;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        int v = this.C.j();
        is is0 = Jk.g(this.B, v);
        boolean z = this.F;
        boolean z1 = this.G;
        Jt jt0 = this.A;
        Qm qm0 = this.C;
        long v1 = this.D;
        bk bk0 = this.E;
        if(is0 == null) {
            jt0.L0(qm0, v1, bk0, z, z1);
            return PJ.a;
        }
        jt0.getClass();
        bk0.c(is0, -1.0f, z1, new Ht(jt0, is0, qm0, v1, bk0, z, z1));
        return PJ.a;
    }
}

