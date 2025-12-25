public abstract class a extends C {
    public final C D;

    public a(C c0) {
        int v = c0.z;
        if(0x40 != c0.A) {
            throw new IllegalArgumentException();
        }
        super(v, 0x40, c0.B, c0.C);
        this.D = c0;
    }

    @Override  // v
    public final void j(r1 r10, boolean z) {
        this.D.j(r10, z);
    }

    @Override  // v
    public final boolean k() {
        return this.D.k();
    }

    @Override  // v
    public final int m(boolean z) {
        return this.D.m(z);
    }

    @Override  // C
    public v p() {
        return new K5(((C)this.D.p()), 1);
    }

    @Override  // C
    public v q() {
        return new pd(((C)this.D.q()));  // initializer: La;-><init>(LC;)V
    }

    @Override  // C
    public final boolean v(int v) {
        return false;
    }

    @Override  // C
    public final y x(v v0) {
        return this.D.x(v0);
    }
}

