public final class It extends bn implements Zi {
    public final int A;
    public final Jt B;
    public final is C;
    public final Qm D;
    public final long E;
    public final bk F;
    public final boolean G;
    public final boolean H;
    public final float I;

    public It(Jt jt0, is is0, Qm qm0, long v, bk bk0, boolean z, boolean z1, float f, int v1) {
        this.A = v1;
        this.B = jt0;
        this.C = is0;
        this.D = qm0;
        this.E = v;
        this.F = bk0;
        this.G = z;
        this.H = z1;
        this.I = f;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        if(this.A != 0) {
            int v = this.D.j();
            is is0 = Jk.g(this.C, v);
            this.B.V0(is0, this.D, this.E, this.F, this.G, this.H, this.I);
            return PJ.a;
        }
        int v1 = this.D.j();
        is is1 = Jk.g(this.C, v1);
        boolean z = this.H;
        Jt jt0 = this.B;
        Qm qm0 = this.D;
        long v2 = this.E;
        bk bk0 = this.F;
        boolean z1 = this.G;
        if(is1 == null) {
            jt0.L0(qm0, v2, bk0, z1, z);
            return PJ.a;
        }
        jt0.getClass();
        It it0 = new It(jt0, is1, qm0, v2, bk0, z1, z, this.I, 0);
        bk0.c(is1, this.I, z, it0);
        return PJ.a;
    }
}

