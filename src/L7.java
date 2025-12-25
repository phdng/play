public final class L7 extends is implements Kf, Ut, r7 {
    public final M7 M;
    public boolean N;
    public bj O;

    public L7(M7 m70, bj bj0) {
        this.M = m70;
        this.O = bj0;
        m70.z = this;
    }

    public final void D0() {
        this.N = false;
        this.M.A = null;
        Pr.s(this);
    }

    @Override  // r7
    public final se a() {
        return Lm.V(this).Q;
    }

    @Override  // r7
    public final long d() {
        return pl.S(Lm.U(this, 0x80).B);
    }

    @Override  // Kf
    public final void e(xn xn0) {
        M7 m70 = this.M;
        if(!this.N) {
            m70.A = null;
            ol.H(this, new j2(this, 5, m70));
            if(m70.A == null) {
                throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?");
            }
            this.N = true;
        }
        ((bj)(((bn)m70.A.A))).n(xn0);
    }

    @Override  // Kf
    public final void g0() {
        this.D0();
    }

    @Override  // r7
    public final jn getLayoutDirection() {
        return Lm.V(this).R;
    }

    @Override  // Ut
    public final void o0() {
        this.D0();
    }
}

