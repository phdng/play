import androidx.compose.ui.draw.a;

public final class K2 extends bn implements dj {
    public final int A;
    public final Object B;
    public final Object C;
    public final dj D;

    public K2(Object object0, Object object1, dj dj0, int v) {
        this.A = v;
        this.B = object0;
        this.C = object1;
        this.D = dj0;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        PJ pJ0 = PJ.a;
        dj dj0 = this.D;
        Object object2 = this.C;
        Object object3 = this.B;
        if(this.A != 0) {
            cb cb0 = (cb)object0;
            if((((Number)object1).intValue() & 3) == 2 && cb0.D()) {
                cb0.Q();
                return pJ0;
            }
            js js0 = a.c(androidx.compose.ui.layout.a.c(gs.a, "Container"), new Vg(((xD)((Ws)object3).getValue()).a, ((Bv)object2)));
            cb0.V(0x2BB5B5D7);
            Ur ur0 = M6.c(B1.A, true, cb0);
            cb0.V(-1323940314);
            int v = cb0.P;
            xw xw0 = cb0.n();
            Ta.i.getClass();
            lb lb0 = Sa.b;
            Ca ca0 = Ik.K(js0);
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
            dj0.k(cb0, 0);
            cb0.r(false);
            cb0.r(true);
            cb0.r(false);
            cb0.r(false);
            return pJ0;
        }
        if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
            ((cb)object0).Q();
            return pJ0;
        }
        mb.a(((n2)object3), ((Y3)object2), ((Ca)dj0), ((cb)object0), 72);
        return pJ0;
    }
}

