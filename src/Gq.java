import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;

public final class Gq implements ej {
    public final boolean A;
    public final l8 B;
    public final String C;
    public final boolean z;

    public Gq(boolean z, boolean z1, l8 l80, String s) {
        this.z = z;
        this.A = z1;
        this.B = l80;
        this.C = s;
    }

    @Override  // ej
    public final Object j(Object object0, Object object1, Object object2) {
        long v2;
        ca ca0 = (ca)object0;
        cb cb0 = (cb)object1;
        if((((Number)object2).intValue() & 17) == 16 && cb0.D()) {
            cb0.Q();
            return PJ.a;
        }
        gs gs0 = gs.a;
        js js0 = a.g(c.e(gs0, 1.0f), 12.0f);
        cb0.V(693286680);
        Ur ur0 = oA.a(e5.a, B1.H, cb0);
        cb0.V(-1323940314);
        int v = cb0.P;
        xw xw0 = cb0.n();
        Ta.i.getClass();
        lb lb0 = Sa.b;
        Ca ca1 = Ik.K(js0);
        cb0.Y();
        if(cb0.O) {
            cb0.m(lb0);
        }
        else {
            cb0.k0();
        }
        D2 d20 = Sa.e;
        pl.L(cb0, d20, ur0);
        D2 d21 = Sa.d;
        pl.L(cb0, d21, xw0);
        D2 d22 = Sa.f;
        if(cb0.O || !Jk.j(cb0.L(), v)) {
            C4.q(v, cb0, v, d22);
        }
        ca1.j(new zD(cb0), cb0, 0);
        cb0.V(2058660585);
        js js1 = pA.a();
        cb0.V(0xE32F0E82);
        Ur ur1 = ba.a(e5.c, cb0);
        cb0.V(-1323940314);
        int v1 = cb0.P;
        xw xw1 = cb0.n();
        Ca ca2 = Ik.K(js1);
        cb0.Y();
        if(cb0.O) {
            cb0.m(lb0);
        }
        else {
            cb0.k0();
        }
        pl.L(cb0, d20, ur1);
        pl.L(cb0, d21, xw1);
        if(cb0.O || !Jk.j(cb0.L(), v1)) {
            C4.q(v1, cb0, v1, d22);
        }
        C4.p(0, ca2, new zD(cb0), cb0, 2058660585);
        EJ eJ0 = Ik.D(cb0);
        Q9 q90 = Ik.v(cb0);
        kI.b(this.C, null, q90.a, 0L, null, Vi.D, null, 0L, null, null, 0L, 0, false, 0, 0, null, eJ0.n, cb0, 0x30000, 0, 0xFFDA);
        pl.f(cb0, c.g(gs0, 4.0f));
        EJ eJ1 = Ik.D(cb0);
        kI.b(this.B.a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, eJ1.l, cb0, 0, 0xC30, 0xD7FE);
        pl.f(cb0, c.g(gs0, 2.0f));
        EJ eJ2 = Ik.D(cb0);
        kI.b(("Serial: " + this.B.f), null, M9.c(Ik.v(cb0).s, 0.7f), 0L, null, null, pG.c, 0L, null, null, 0L, 0, false, 0, 0, null, eJ2.l, cb0, 0, 0, 0xFFBA);
        pl.f(cb0, c.g(gs0, 2.0f));
        l8 l80 = this.B;
        String s = "Valid until: " + l80.d;
        yI yI0 = Ik.D(cb0).l;
        if(l80.h) {
            cb0.V(0xF3590EC);
            v2 = Ik.v(cb0).w;
        }
        else {
            cb0.V(0xF359A39);
            v2 = M9.c(Ik.v(cb0).s, 0.7f);
        }
        cb0.r(false);
        kI.b(s, null, v2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb0, 0, 0, 0xFFFA);
        C4.s(cb0, false, true, false, false);
        if(this.z) {
            cb0.V(1890748605);
            Ok ok0 = CM.s;
            if(ok0 == null) {
                Nk nk0 = new Nk("Filled.GppMaybe");
                GE gE0 = new GE(M9.b);
                aw aw0 = new aw(0);
                aw0.g(12.0f, 2.0f);
                aw0.e(4.0f, 5.0f);
                aw0.k(6.09f);
                aw0.c(0.0f, 5.05f, 3.41f, 9.76f, 8.0f, 10.91f);
                aw0.c(4.59f, -1.15f, 8.0f, -5.86f, 8.0f, -10.91f);
                aw0.j(5.0f);
                aw0.e(12.0f, 2.0f);
                aw0.a();
                aw0.g(13.0f, 16.0f);
                aw0.d(-2.0f);
                aw0.k(-2.0f);
                aw0.d(2.0f);
                aw0.j(16.0f);
                aw0.a();
                aw0.g(13.0f, 12.0f);
                aw0.d(-2.0f);
                aw0.j(7.0f);
                aw0.d(2.0f);
                aw0.j(12.0f);
                aw0.a();
                Nk.a(nk0, aw0.a, gE0);
                ok0 = nk0.b();
                CM.s = ok0;
            }
            Q9 q91 = Ik.v(cb0);
            Fk.a(ok0, "Certificate Warning", c.l(gs0, 24.0f), q91.w, cb0, 0x1B0, 0);
        }
        else if(!this.A || !l80.q) {
            cb0.V(0x70BD5BF8);
        }
        else {
            cb0.V(0x70B845D9);
            Ok ok1 = qJ.G;
            if(ok1 == null) {
                Nk nk1 = new Nk("Filled.GppGood");
                GE gE1 = new GE(M9.b);
                aw aw1 = new aw(0);
                aw1.g(12.0f, 2.0f);
                aw1.e(4.0f, 5.0f);
                aw1.k(6.09f);
                aw1.c(0.0f, 5.05f, 3.41f, 9.76f, 8.0f, 10.91f);
                aw1.c(4.59f, -1.15f, 8.0f, -5.86f, 8.0f, -10.91f);
                aw1.j(5.0f);
                aw1.e(12.0f, 2.0f);
                aw1.a();
                aw1.g(10.94f, 15.54f);
                aw1.e(7.4f, 12.0f);
                aw1.f(1.41f, -1.41f);
                aw1.f(2.12f, 2.12f);
                aw1.f(4.24f, -4.24f);
                aw1.f(1.41f, 1.41f);
                aw1.e(10.94f, 15.54f);
                aw1.a();
                Nk.a(nk1, aw1.a, gE1);
                ok1 = nk1.b();
                qJ.G = ok1;
            }
            Q9 q92 = Ik.v(cb0);
            Fk.a(ok1, "Trusted Google Root CA", c.l(gs0, 24.0f), q92.a, cb0, 0x1B0, 0);
        }
        cb0.r(false);
        C4.s(cb0, false, true, false, false);
        return PJ.a;
    }
}

