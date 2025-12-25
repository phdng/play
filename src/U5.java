public final class U5 extends C {
    public final int D;

    public U5(int v, int v1, int v2, g g0, int v3) {
        this.D = v3;
        super(v, v1, v2, g0);
    }

    public U5(boolean z, int v, g g0, int v1) {
        this.D = v1;
        super((z ? 1 : 2), 0x80, v, g0);
    }

    @Override  // v
    public final void j(r1 r10, boolean z) {
        switch(this.D) {
            case 0: {
                v v1 = this.C.d();
                boolean z2 = this.w();
                if(z) {
                    r10.F((!z2 && !v1.k() ? this.A : this.A | 0x20), this.B);
                }
                if(z2) {
                    r10.z(0x80);
                    v1.j(r10, true);
                    r10.z(0);
                    r10.z(0);
                    return;
                }
                v1.j(r10, false);
                return;
            }
            case 1: {
                v v2 = this.C.d().p();
                boolean z3 = this.w();
                if(z) {
                    r10.F((!z3 && !v2.k() ? this.A : this.A | 0x20), this.B);
                }
                if(z3) {
                    r10.B(v2.m(true));
                }
                v2.j(r10.m(), z3);
                return;
            }
            default: {
                v v0 = this.C.d().q();
                boolean z1 = this.w();
                if(z) {
                    r10.F((!z1 && !v0.k() ? this.A : this.A | 0x20), this.B);
                }
                if(z1) {
                    r10.B(v0.m(true));
                }
                v0.j(r10.n(), z1);
            }
        }
    }

    @Override  // v
    public final boolean k() {
        switch(this.D) {
            case 0: {
                return this.w() || this.C.d().k();
            }
            case 1: {
                return this.w() || this.C.d().p().k();
            }
            default: {
                return this.w() || this.C.d().q().k();
            }
        }
    }

    @Override  // v
    public final int m(boolean z) {
        switch(this.D) {
            case 0: {
                v v2 = this.C.d();
                boolean z2 = this.w();
                int v3 = v2.m(z2);
                if(z2) {
                    v3 += 3;
                }
                return z ? v3 + r1.r(this.B) : v3;
            }
            case 1: {
                v v4 = this.C.d().p();
                boolean z3 = this.w();
                int v5 = v4.m(z3);
                if(z3) {
                    v5 += r1.p(v5);
                }
                return z ? v5 + r1.r(this.B) : v5;
            }
            default: {
                v v0 = this.C.d().q();
                boolean z1 = this.w();
                int v1 = v0.m(z1);
                if(z1) {
                    v1 += r1.p(v1);
                }
                return z ? v1 + r1.r(this.B) : v1;
            }
        }
    }

    @Override  // C
    public v p() {
        return this.D != 1 ? super.p() : this;
    }

    @Override  // C
    public v q() {
        return this.D != 1 && this.D != 2 ? super.q() : this;
    }

    @Override  // C
    public final y x(v v0) {
        switch(this.D) {
            case 0: {
                return new R5(v0);  // initializer: Ly;-><init>(Lv;)V
            }
            case 1: {
                y y1 = new gd(v0);  // initializer: Ly;-><init>(Lv;)V
                y1.B = -1;
                return y1;
            }
            default: {
                y y0 = new ud(v0);  // initializer: Ly;-><init>(Lv;)V
                y0.B = -1;
                return y0;
            }
        }
    }
}

