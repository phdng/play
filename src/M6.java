public abstract class M6 {
    public static final P6 a;
    public static final c3 b;

    static {
        M6.a = new P6(B1.A, false);
        M6.b = c3.d;
    }

    public static final void a(js js0, cb cb0, int v) {
        cb0.W(-211209833);
        if((((v & 14) == 0 ? (cb0.f(js0) ? 4 : 2) | v : v) & 11) != 2 || !cb0.D()) {
            cb0.V(0x207BAF9A);
            int v1 = cb0.P;
            js js1 = Wl.G(cb0, js0);
            xw xw0 = cb0.n();
            Ta.i.getClass();
            lb lb0 = Sa.b;
            cb0.V(1405779621);
            cb0.Y();
            if(cb0.O) {
                cb0.m(new j6(lb0, 1));
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, Sa.e, M6.b);
            pl.L(cb0, Sa.d, xw0);
            pl.L(cb0, Sa.c, js1);
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v1)) {
                C4.q(v1, cb0, v1, d20);
            }
            cb0.r(true);
            cb0.r(false);
            cb0.r(false);
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new S2(js0, v, 1);
        }
    }

    public static final void b(Zp zp0, Sw sw0, Rr rr0, jn jn0, int v, int v1, o6 o60) {
        o6 o62;
        Object object0 = rr0.q();
        L6 l60 = object0 instanceof L6 ? ((L6)object0) : null;
        if(l60 == null) {
            o62 = o60;
        }
        else {
            o6 o61 = l60.M;
            o62 = o61 == null ? o60 : o61;
        }
        Zp.e(zp0, sw0, o62.a(((long)sw0.A) & 0xFFFFFFFFL | ((long)sw0.z) << 0x20, ((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20, jn0));
    }

    public static final Ur c(o6 o60, boolean z, cb cb0) {
        Ur ur0;
        cb0.V(56522820);
        if(!o60.equals(B1.A) || z) {
            cb0.V(0x1E7B2B64);
            boolean z1 = cb0.f(o60);
            boolean z2 = cb0.f(Boolean.valueOf(z));
            P6 p60 = cb0.L();
            if(z2 || z1 || p60 == Xa.a) {
                p60 = new P6(o60, z);
                cb0.h0(p60);
            }
            cb0.r(false);
            ur0 = p60;
        }
        else {
            ur0 = M6.a;
        }
        cb0.r(false);
        return ur0;
    }
}

