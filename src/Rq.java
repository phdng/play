import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.c;

public final class Rq implements dj {
    public final Ws A;
    public final Object B;
    public final int z;

    public Rq(Hr hr0, Ws ws0) {
        this.z = 1;
        super();
        this.B = hr0;
        this.A = ws0;
    }

    public Rq(Ws ws0, YE yE0) {
        this.z = 0;
        super();
        this.A = ws0;
        this.B = yE0;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        Ok ok0;
        PJ pJ0 = PJ.a;
        Ws ws0 = this.A;
        Object object2 = this.B;
        if(this.z != 0) {
            if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                ((cb)object0).Q();
                return pJ0;
            }
            ((cb)object0).V(0x17BB63B7);
            boolean z = ((cb)object0).h(((Hr)object2));
            Nq nq0 = ((cb)object0).L();
            if(z || nq0 == Xa.a) {
                nq0 = new Nq(((Hr)object2), 3);
                ((cb)object0).h0(nq0);
            }
            ((cb)object0).r(false);
            CM.g(nq0, null, !((Boolean)ws0.getValue()).booleanValue(), null, null, null, null, null, null, Ka.i, ((cb)object0), 0x30000000, 506);
            return pJ0;
        }
        cb cb0 = (cb)object0;
        if((((Number)object1).intValue() & 3) == 2 && cb0.D()) {
            cb0.Q();
            return pJ0;
        }
        gs gs0 = gs.a;
        iA iA0 = jA.a(24.0f);
        js js0 = Wl.r(c.b, iA0);
        qF qF0 = R9.a;
        js js1 = a.b(js0, M9.c(((Q9)cb0.k(qF0)).p, 0.2f), Fd.i);
        cb0.V(0x2BB5B5D7);
        Ur ur0 = M6.c(B1.E, false, cb0);
        cb0.V(-1323940314);
        int v = cb0.P;
        xw xw0 = cb0.n();
        Ta.i.getClass();
        lb lb0 = Sa.b;
        Ca ca0 = Ik.K(js1);
        cb0.Y();
        if(cb0.O) {
            cb0.m(lb0);
        }
        else {
            cb0.k0();
        }
        pl.L(cb0, Sa.e, ur0);
        pl.L(cb0, Sa.d, xw0);
        D2 d20 = Sa.f;
        if(cb0.O || !Jk.j(cb0.L(), v)) {
            C4.q(v, cb0, v, d20);
        }
        C4.p(0, ca0, new zD(cb0), cb0, 2058660585);
        if(((Boolean)ws0.getValue()).booleanValue()) {
            ok0 = CM.q;
            if(ok0 == null) {
                Nk nk0 = new Nk("Filled.DarkMode");
                GE gE0 = new GE(M9.b);
                aw aw0 = new aw(0);
                aw0.g(12.0f, 3.0f);
                aw0.c(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
                aw0.i(4.03f, 9.0f, 9.0f, 9.0f);
                aw0.i(9.0f, -4.03f, 9.0f, -9.0f);
                aw0.c(0.0f, -0.46f, -0.04f, -0.92f, -0.1f, -1.36f);
                aw0.c(-0.98f, 1.37f, -2.58f, 2.26f, -4.4f, 2.26f);
                aw0.c(-2.98f, 0.0f, -5.4f, -2.42f, -5.4f, -5.4f);
                aw0.c(0.0f, -1.81f, 0.89f, -3.42f, 2.26f, -4.4f);
                aw0.b(12.92f, 3.04f, 12.46f, 3.0f, 12.0f, 3.0f);
                aw0.e(12.0f, 3.0f);
                aw0.a();
                Nk.a(nk0, aw0.a, gE0);
                ok0 = nk0.b();
                CM.q = ok0;
            }
        }
        else {
            ok0 = cl.a;
            if(ok0 == null) {
                Nk nk1 = new Nk("Filled.LightMode");
                GE gE1 = new GE(M9.b);
                aw aw1 = new aw(0);
                aw1.g(12.0f, 7.0f);
                aw1.c(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
                aw1.i(2.24f, 5.0f, 5.0f, 5.0f);
                aw1.i(5.0f, -2.24f, 5.0f, -5.0f);
                aw1.h(14.76f, 7.0f, 12.0f, 7.0f);
                aw1.e(12.0f, 7.0f);
                aw1.a();
                aw1.g(2.0f, 13.0f);
                aw1.f(2.0f, 0.0f);
                aw1.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                aw1.i(-0.45f, -1.0f, -1.0f, -1.0f);
                aw1.f(-2.0f, 0.0f);
                aw1.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                aw1.h(1.45f, 13.0f, 2.0f, 13.0f);
                aw1.a();
                aw1.g(20.0f, 13.0f);
                aw1.f(2.0f, 0.0f);
                aw1.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                aw1.i(-0.45f, -1.0f, -1.0f, -1.0f);
                aw1.f(-2.0f, 0.0f);
                aw1.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                aw1.h(19.450001f, 13.0f, 20.0f, 13.0f);
                aw1.a();
                aw1.g(11.0f, 2.0f);
                aw1.k(2.0f);
                aw1.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                aw1.i(1.0f, -0.45f, 1.0f, -1.0f);
                aw1.j(2.0f);
                aw1.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                aw1.h(11.0f, 1.45f, 11.0f, 2.0f);
                aw1.a();
                aw1.g(11.0f, 20.0f);
                aw1.k(2.0f);
                aw1.c(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                aw1.i(1.0f, -0.45f, 1.0f, -1.0f);
                aw1.k(-2.0f);
                aw1.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                aw1.b(11.45f, 19.0f, 11.0f, 19.450001f, 11.0f, 20.0f);
                aw1.a();
                aw1.g(5.99f, 4.58f);
                aw1.c(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
                aw1.c(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
                aw1.f(1.06f, 1.06f);
                aw1.c(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
                aw1.i(0.39f, -1.03f, 0.0f, -1.41f);
                aw1.e(5.99f, 4.58f);
                aw1.a();
                aw1.g(18.360001f, 16.950001f);
                aw1.c(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
                aw1.c(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
                aw1.f(1.06f, 1.06f);
                aw1.c(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
                aw1.c(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
                aw1.e(18.360001f, 16.950001f);
                aw1.a();
                aw1.g(19.42f, 5.99f);
                aw1.c(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
                aw1.c(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
                aw1.f(-1.06f, 1.06f);
                aw1.c(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
                aw1.i(1.03f, 0.39f, 1.41f, 0.0f);
                aw1.e(19.42f, 5.99f);
                aw1.a();
                aw1.g(7.05f, 18.360001f);
                aw1.c(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
                aw1.c(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
                aw1.f(-1.06f, 1.06f);
                aw1.c(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
                aw1.i(1.03f, 0.39f, 1.41f, 0.0f);
                aw1.e(7.05f, 18.360001f);
                aw1.a();
                Nk.a(nk1, aw1.a, gE1);
                ok0 = nk1.b();
                cl.a = ok0;
            }
        }
        long v1 = ((Q9)cb0.k(qF0)).b;
        js js2 = c.l(gs0, 24.0f);
        float f = ((Number)((YE)object2).getValue()).floatValue();
        Fk.a(ok0, "Toggle theme", (f == 0.0f ? js2 : androidx.compose.ui.graphics.a.a(js2, 0.0f, 0.0f, 0.0f, 0.0f, f, null, false, 0x1FEFF)), v1, cb0, 0x30, 0);
        C4.s(cb0, false, true, false, false);
        return pJ0;
    }
}

