public abstract class Sv {
    public static final long a;
    public static final int b;

    static {
        Sv.a = AI.c;
    }

    public static final Rv a(Rv rv0, int v, int v1, long v2, dI dI0, ex ex0, mp mp0, int v3, int v4, qI qI0) {
        int v5 = v;
        int v6 = v1;
        dI dI1 = dI0;
        ex ex1 = ex0;
        mp mp1 = mp0;
        int v7 = v3;
        int v8 = v4;
        qI qI1 = qI0;
        if((cH.a(v, 0x80000000) || cH.a(v, rv0.a)) && (pl.I(v2) || AI.a(v2, rv0.c)) && (dI1 == null || dI1.equals(rv0.d)) && (lH.a(v6, 0x80000000) || lH.a(v6, rv0.b)) && (ex1 == null || ex1.equals(rv0.e)) && (mp1 == null || mp1.equals(rv0.f)) && (v7 == 0 || v7 == rv0.g) && (tk.a(v8, 0x80000000) || tk.a(v8, rv0.h)) && (qI1 == null || qI1.equals(rv0.i))) {
            return rv0;
        }
        long v9 = pl.I(v2) ? rv0.c : v2;
        if(dI1 == null) {
            dI1 = rv0.d;
        }
        if(cH.a(v, 0x80000000)) {
            v5 = rv0.a;
        }
        if(lH.a(v6, 0x80000000)) {
            v6 = rv0.b;
        }
        ex ex2 = rv0.e;
        if(ex2 != null && ex1 == null) {
            ex1 = ex2;
        }
        if(mp1 == null) {
            mp1 = rv0.f;
        }
        if(v7 == 0) {
            v7 = rv0.g;
        }
        if(tk.a(v8, 0x80000000)) {
            v8 = rv0.h;
        }
        if(qI1 == null) {
            qI1 = rv0.i;
        }
        return new Rv(v5, v6, v9, dI1, ex1, mp1, v7, v8, qI1);
    }
}

