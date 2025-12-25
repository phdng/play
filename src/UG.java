public abstract class Ug {
    public static final QE a;
    public static final QE b;
    public static final QE c;

    static {
        Ug.a = qJ.n0(400.0f, null, 5);
        Ug.b = qJ.n0(400.0f, new Il(0x100000001L), 1);
        Ug.c = qJ.n0(400.0f, new Pl(0x100000001L), 1);
    }

    public static Yg a(oJ oJ0, int v) {
        if((v & 1) != 0) {
            oJ0 = qJ.n0(400.0f, new Pl(0x100000001L), 1);
        }
        n6 n60 = B1.I;
        g2 g20 = g2.b0;
        if(Jk.j(n60, B1.G)) {
            return new Yg(new cJ(null, new w8(B1.B, new Tg(0, g20), oJ0, true), false, null, 59));
        }
        return Jk.j(n60, n60) ? new Yg(new cJ(null, new w8(B1.F, new Tg(0, g20), oJ0, true), false, null, 59)) : new Yg(new cJ(null, new w8(B1.E, new Tg(0, g20), oJ0, true), false, null, 59));
    }

    public static Yg b(oJ oJ0, int v) {
        if((v & 1) != 0) {
            oJ0 = qJ.n0(400.0f, null, 5);
        }
        return new Yg(new cJ(new mh(0.0f, oJ0), null, false, null, 62));
    }

    public static hh c(oJ oJ0, int v) {
        if((v & 1) != 0) {
            oJ0 = qJ.n0(400.0f, null, 5);
        }
        return new hh(new cJ(new mh(0.0f, oJ0), null, false, null, 62));
    }

    public static hh d(oJ oJ0, int v) {
        if((v & 1) != 0) {
            oJ0 = qJ.n0(400.0f, new Pl(0x100000001L), 1);
        }
        n6 n60 = B1.I;
        g2 g20 = g2.c0;
        if(Jk.j(n60, B1.G)) {
            return new hh(new cJ(null, new w8(B1.B, new Tg(1, g20), oJ0, true), false, null, 59));
        }
        return Jk.j(n60, n60) ? new hh(new cJ(null, new w8(B1.F, new Tg(1, g20), oJ0, true), false, null, 59)) : new hh(new cJ(null, new w8(B1.E, new Tg(1, g20), oJ0, true), false, null, 59));
    }
}

