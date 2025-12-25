public interface Mf extends se {
    static void D(Mf mf0, x3 x30, j7 j70, float f, CF cF0, int v) {
        if((v & 4) != 0) {
            f = 1.0f;
        }
        if((v & 8) != 0) {
            cF0 = uh.a;
        }
        mf0.U(x30, j70, f, cF0, null, 3);
    }

    void F(long arg1, long arg2, long arg3, float arg4, Nf arg5, r6 arg6, int arg7);

    void H(long arg1, float arg2, float arg3, long arg4, long arg5, float arg6, Nf arg7, r6 arg8, int arg9);

    static void K(Mf mf0, n3 n30, long v, long v1, long v2, float f, r6 r60, int v3, int v4) {
        mf0.j0(n30, ((v4 & 2) == 0 ? v : Il.b), v1, Il.b, ((v4 & 16) == 0 ? v2 : v1), f, uh.a, r60, 3, ((v4 & 0x200) == 0 ? v3 : 1));
    }

    static void N(Mf mf0, long v, float f, long v1, int v2) {
        mf0.Y(v, f, ((v2 & 4) == 0 ? v1 : mf0.w()), 1.0f, uh.a, null, 3);
    }

    static void S(Mf mf0, long v, long v1, long v2, int v3) {
        long v4 = (v3 & 2) == 0 ? v1 : Wt.b;
        mf0.F(v, v4, ((v3 & 4) == 0 ? v2 : Mf.r0(mf0.d(), v4)), 1.0f, uh.a, null, ((v3 & 0x40) == 0 ? 0 : 3));
    }

    void U(x3 arg1, j7 arg2, float arg3, Nf arg4, r6 arg5, int arg6);

    void Y(long arg1, float arg2, long arg3, float arg4, Nf arg5, r6 arg6, int arg7);

    static void Z(xn xn0, GE gE0, long v, long v1, long v2, Nf nf0, int v3) {
        long v4 = (v3 & 2) == 0 ? v : Wt.b;
        long v5 = (v3 & 4) == 0 ? v1 : Mf.r0(xn0.z.d(), v4);
        Nf nf1 = (v3 & 0x20) == 0 ? nf0 : uh.a;
        xn0.h(gE0, v4, v5, v2, 1.0f, nf1, null, 3);
    }

    G7 c0();

    default long d() {
        return this.c0().q();
    }

    void d0(x3 arg1, long arg2, float arg3, Nf arg4, r6 arg5, int arg6);

    static void f(Mf mf0, long v, long v1, long v2, float f, int v3, int v4) {
        mf0.k(v, v1, v2, f, ((v4 & 16) == 0 ? v3 : 0), 1.0f, null, 3);
    }

    jn getLayoutDirection();

    void j0(n3 arg1, long arg2, long arg3, long arg4, long arg5, float arg6, Nf arg7, r6 arg8, int arg9, int arg10);

    void k(long arg1, long arg2, long arg3, float arg4, int arg5, float arg6, r6 arg7, int arg8);

    void m0(long arg1, long arg2, long arg3, long arg4, Nf arg5, float arg6, r6 arg7, int arg8);

    static void p0(xn xn0, n3 n30, r6 r60) {
        W7 w70 = xn0.z.z.c;
        q3 q30 = xn0.z.c(null, uh.a, 1.0f, r60, 3, 1);
        w70.q(n30, Wt.b, q30);
    }

    static void r(xn xn0, j7 j70, long v, long v1, float f, Nf nf0, int v2) {
        long v3 = (v2 & 2) == 0 ? v : Wt.b;
        long v4 = (v2 & 4) == 0 ? v1 : Mf.r0(xn0.z.d(), v3);
        Nf nf1 = (v2 & 16) == 0 ? nf0 : uh.a;
        xn0.e(j70, v3, v4, ((v2 & 8) == 0 ? f : 1.0f), nf1, null, 3);
    }

    static long r0(long v, long v1) {
        return Jk.d(xD.d(v) - Wt.d(v1), xD.b(v) - Wt.e(v1));
    }

    default long w() {
        long v = this.c0().q();
        return pl.d(xD.d(v) / 2.0f, xD.b(v) / 2.0f);
    }

    static void y(Mf mf0, long v, long v1, long v2, long v3, Nf nf0, int v4) {
        mf0.m0(v, ((v4 & 2) == 0 ? v1 : Wt.b), v2, v3, nf0, 1.0f, null, 3);
    }
}

