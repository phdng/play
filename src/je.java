public abstract class JE {
    public static final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final int e;

    static {
        JE.a = 0x141600000L;
        JE.b = 0x100000000L;
        JE.c = M9.g;
        JE.d = M9.b;
    }

    public static final IE a(IE iE0, long v, j7 j70, float f, long v1, Vi vi0, Ti ti0, Ui ui0, pG pG0, String s, long v2, f6 f60, cI cI0, Ip ip0, long v3, iH iH0, aD aD0, jx jx0, Nf nf0) {
        long v6;
        cI cI2;
        f6 f61;
        bI bI0;
        Nf nf1;
        if(!pl.I(v1) && !AI.a(v1, iE0.b)) {
            nf1 = nf0;
        }
        else if((j70 != null || v == M9.h || M9.d(v, iE0.a.a())) && (ti0 == null || ti0.equals(iE0.d)) && (vi0 == null || vi0.equals(iE0.c)) && (pG0 == null || pG0 == iE0.f) && (pl.I(v2) || AI.a(v2, iE0.h)) && (iH0 == null || iH0.equals(iE0.m)) && Jk.j(j70, iE0.a.b()) && (j70 == null || f == iE0.a.c()) && (ui0 == null || ui0.equals(iE0.e)) && (s == null || s.equals(iE0.g)) && (f60 == null || f60.equals(iE0.i)) && (cI0 == null || cI0.equals(iE0.j)) && (ip0 == null || ip0.equals(iE0.k)) && (v3 == M9.h || M9.d(v3, iE0.l)) && (aD0 == null || aD0.equals(iE0.n)) && (jx0 == null || jx0.equals(iE0.o))) {
            nf1 = nf0;
            if(nf1 == null || nf1.equals(iE0.p)) {
                return iE0;
            }
        }
        else {
            nf1 = nf0;
        }
        aI aI0 = aI.a;
        if(j70 != null) {
            bI0 = B1.h(j70, f);
        }
        else if(v == M9.h) {
            bI0 = aI0;
        }
        else {
            bI0 = new aa(v);
        }
        bI bI1 = iE0.a;
        bI1.getClass();
        if(bI0 instanceof l7 && bI1 instanceof l7) {
            float f1 = ((l7)bI0).b;
            if(Float.isNaN(f1)) {
                f1 = bI1.c();
            }
            bI0 = new l7(((l7)bI0).a, f1);
        }
        else if(!(bI0 instanceof l7) || bI1 instanceof l7) {
            if(!(bI0 instanceof l7) && bI1 instanceof l7) {
                bI0 = bI1;
            }
            else if(bI0.equals(aI0)) {
                bI0 = bI1;
            }
        }
        pG pG1 = pG0 == null ? iE0.f : pG0;
        long v4 = pl.I(v1) ? iE0.b : v1;
        Vi vi1 = vi0 == null ? iE0.c : vi0;
        Ti ti1 = ti0 == null ? iE0.d : ti0;
        Ui ui1 = ui0 == null ? iE0.e : ui0;
        String s1 = s == null ? iE0.g : s;
        long v5 = pl.I(v2) ? iE0.h : v2;
        if(f60 == null) {
            f60 = iE0.i;
        }
        cI cI1 = cI0 == null ? iE0.j : cI0;
        Ip ip1 = ip0 == null ? iE0.k : ip0;
        if(v3 == M9.h) {
            f61 = f60;
            cI2 = cI1;
            v6 = iE0.l;
        }
        else {
            f61 = f60;
            cI2 = cI1;
            v6 = v3;
        }
        iH iH1 = iH0 == null ? iE0.m : iH0;
        aD aD1 = aD0 == null ? iE0.n : aD0;
        jx jx1 = iE0.o == null ? jx0 : iE0.o;
        if(nf1 == null) {
            nf1 = iE0.p;
        }
        return new IE(bI0, v4, vi1, ti1, ui1, pG1, s1, v5, f61, cI2, ip1, v6, iH1, aD1, jx1, nf1);
    }

    public static final Object b(Object object0, Object object1, float f) {
        return ((double)f) < 0.5 ? object0 : object1;
    }

    public static final long c(long v, long v1, float f) {
        if(!pl.I(v) && !pl.I(v1)) {
            if(pl.I(v) || pl.I(v1)) {
                throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
            }
            if(!BI.a(AI.b(v), AI.b(v1))) {
                throw new IllegalArgumentException(("Cannot perform operation for " + BI.b(AI.b(v)) + " and " + BI.b(AI.b(v1))).toString());
            }
            return pl.J(0xFF00000000L & v, f * AI.c(v1) + (1.0f - f) * AI.c(v));
        }
        return ((AI)JE.b(new AI(v), new AI(v1), f)).a;
    }
}

