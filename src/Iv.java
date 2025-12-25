public final class Iv extends is implements Kf, qn {
    public Hv M;
    public boolean N;
    public o6 O;
    public h1 P;
    public float Q;
    public r6 R;

    public final boolean D0() {
        return this.N && this.M.c() != xD.c;
    }

    public static boolean E0(long v) {
        if(!xD.a(v, xD.c)) {
            float f = xD.b(v);
            return !Float.isInfinite(f) && !Float.isNaN(f);
        }
        return false;
    }

    public static boolean F0(long v) {
        if(!xD.a(v, xD.c)) {
            float f = xD.d(v);
            return !Float.isInfinite(f) && !Float.isNaN(f);
        }
        return false;
    }

    public final long G0(long v) {
        boolean z = false;
        boolean z1 = xb.d(v) && xb.c(v);
        if(xb.f(v) && xb.e(v)) {
            z = true;
        }
        if(!this.D0() && z1 || z) {
            return xb.a(v, xb.h(v), 0, xb.g(v), 0, 10);
        }
        long v1 = this.M.c();
        int v2 = Iv.F0(v1) ? Pr.z(xD.d(v1)) : xb.j(v);
        int v3 = Iv.E0(v1) ? Pr.z(xD.b(v1)) : xb.i(v);
        long v4 = Jk.d(Fd.o(v, v2), Fd.n(v, v3));
        if(this.D0()) {
            long v5 = Jk.d((Iv.F0(this.M.c()) ? xD.d(this.M.c()) : xD.d(v4)), (Iv.E0(this.M.c()) ? xD.b(this.M.c()) : xD.b(v4)));
            if(xD.d(v4) == 0.0f || xD.b(v4) == 0.0f) {
                return xb.a(v, Fd.o(v, Pr.z(xD.d(xD.b))), 0, Fd.n(v, Pr.z(xD.b(xD.b))), 0, 10);
            }
            v4 = Jk.O(v5, this.P.g(v5, v4));
        }
        return xb.a(v, Fd.o(v, Pr.z(xD.d(v4))), 0, Fd.n(v, Pr.z(xD.b(v4))), 0, 10);
    }

    @Override  // qn
    public final Vr b(Wr wr0, Rr rr0, long v) {
        Sw sw0 = rr0.b(this.G0(v));
        int v1 = sw0.z;
        int v2 = sw0.A;
        F3 f30 = new F3(sw0, 4);
        return wr0.T(v1, v2, Kg.z, f30);
    }

    // Deobfuscation rating: LOW(20)
    @Override  // qn
    public final int b0(Yp yp0, Rr rr0, int v) {
        return this.D0() ? Math.max(xb.i(this.G0(Fd.e(v, 0, 13))), rr0.P(v)) : rr0.P(v);
    }

    // Deobfuscation rating: LOW(20)
    @Override  // qn
    public final int c(Yp yp0, Rr rr0, int v) {
        return this.D0() ? Math.max(xb.j(this.G0(Fd.e(0, v, 7))), rr0.M(v)) : rr0.M(v);
    }

    @Override  // Kf
    public final void e(xn xn0) {
        long v = this.M.c();
        boolean z = Iv.F0(v);
        Y7 y70 = xn0.z;
        long v1 = Jk.d((z ? xD.d(v) : xD.d(y70.d())), (Iv.E0(v) ? xD.b(v) : xD.b(y70.d())));
        long v2 = xD.d(y70.d()) != 0.0f && xD.b(y70.d()) != 0.0f ? Jk.O(v1, this.P.g(v1, y70.d())) : xD.b;
        long v3 = this.O.a(pl.a(Pr.z(xD.d(v2)), Pr.z(xD.b(v2))), pl.a(Pr.z(xD.d(y70.d())), Pr.z(xD.b(y70.d()))), xn0.getLayoutDirection());
        float f = (float)(((int)(v3 >> 0x20)));
        float f1 = (float)(((int)(v3 & 0xFFFFFFFFL)));
        ((G7)((r1)y70.A.A).A).o().p(f, f1);
        Hv hv0 = this.M;
        float f2 = this.Q;
        r6 r60 = this.R;
        if(hv0.c != f2) {
            hv0.a(f2);
            hv0.c = f2;
        }
        if(!Jk.j(hv0.b, r60)) {
            hv0.b(r60);
            hv0.b = r60;
        }
        jn jn0 = xn0.getLayoutDirection();
        if(hv0.d != jn0) {
            hv0.d = jn0;
        }
        float f3 = xD.d(y70.d()) - xD.d(v2);
        float f4 = xD.b(y70.d()) - xD.b(v2);
        ((r1)y70.A.A).t(0.0f, 0.0f, f3, f4);
        if(f2 > 0.0f && xD.d(v2) > 0.0f && xD.b(v2) > 0.0f) {
            hv0.d(xn0);
        }
        ((r1)y70.A.A).t(-0.0f, -0.0f, -f3, -f4);
        ((G7)((r1)y70.A.A).A).o().p(-f, -f1);
        xn0.b();
    }

    // Deobfuscation rating: LOW(20)
    @Override  // qn
    public final int i(Yp yp0, Rr rr0, int v) {
        return this.D0() ? Math.max(xb.j(this.G0(Fd.e(0, v, 7))), rr0.A(v)) : rr0.A(v);
    }

    // Deobfuscation rating: LOW(20)
    @Override  // qn
    public final int t(Yp yp0, Rr rr0, int v) {
        return this.D0() ? Math.max(xb.i(this.G0(Fd.e(v, 0, 13))), rr0.e(v)) : rr0.e(v);
    }

    @Override
    public final String toString() {
        return "PainterModifier(painter=" + this.M + ", sizeToIntrinsics=" + this.N + ", alignment=" + this.O + ", alpha=" + this.Q + ", colorFilter=" + this.R + ')';
    }
}

