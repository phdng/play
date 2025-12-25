public abstract class R1 {
    public static final float a;
    public static final float b;

    static {
        R1.a = 8.0f;
        R1.b = 12.0f;
    }

    public static final void a(Zi zi0, js js0, De de0, Ca ca0, cb cb0, int v, int v1) {
        js js1;
        cb0.W(63450171);
        int v2 = (v & 6) == 0 ? (cb0.h(zi0) ? 4 : 2) | v : v;
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            js1 = js0;
        }
        else if((v & 0x30) == 0) {
            js1 = js0;
            v2 |= (cb0.f(js0) ? 0x20 : 16);
        }
        else {
            js1 = js0;
        }
        if((v & 0x180) == 0) {
            v2 |= (cb0.f(de0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (cb0.h(ca0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !cb0.D()) {
            js js2 = (v1 & 2) == 0 ? js1 : gs.a;
            R1.c(zi0, js2, de0, ca0, cb0, v2 & 0x1FFE);
            js1 = js2;
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new O1(zi0, js1, de0, ca0, v, v1);
        }
    }

    public static final void b(Zi zi0, Ca ca0, js js0, dj dj0, dj dj1, dj dj2, dj dj3, cD cD0, long v, long v1, long v2, long v3, float f, De de0, cb cb0, int v4, int v5, int v6) {
        De de1;
        float f1;
        long v14;
        long v13;
        long v12;
        long v11;
        cD cD1;
        dj dj5;
        js js1;
        long v17;
        dj dj6;
        int v16;
        De de2;
        int v15;
        float f2;
        js js2;
        dj dj4;
        cb0.W(0x83F12AD0);
        int v7 = (v4 & 6) == 0 ? (cb0.h(zi0) ? 4 : 2) | v4 : v4;
        if((v4 & 0x30) == 0) {
            v7 |= (cb0.h(ca0) ? 0x20 : 16);
        }
        int v8 = v7 | 0xD80;
        if((v6 & 16) != 0) {
            v8 = v7 | 0x6D80;
            dj4 = dj1;
        }
        else if((v4 & 0x6000) == 0) {
            dj4 = dj1;
            v8 |= (cb0.h(dj4) ? 0x4000 : 0x2000);
        }
        else {
            dj4 = dj1;
        }
        if((0x30000 & v4) == 0) {
            v8 |= (cb0.h(dj2) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v4) == 0) {
            v8 |= (cb0.h(dj3) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v4) == 0) {
            v8 |= 0x400000;
        }
        if((0x6000000 & v4) == 0) {
            v8 |= 0x2000000;
        }
        if((0x30000000 & v4) == 0) {
            v8 |= 0x10000000;
        }
        int v9 = (v5 & 6) == 0 ? 2 | v5 : v5;
        if((v5 & 0x30) == 0) {
            v9 |= 16;
        }
        int v10 = v9 | 0x180;
        if((0x2000 & v6) != 0) {
            v10 = v9 | 0xD80;
        }
        else if((v5 & 0xC00) == 0) {
            v10 |= (cb0.f(de0) ? 0x800 : 0x400);
        }
        if((306783379 & v8) != 306783378 || (v10 & 0x493) != 1170 || !cb0.D()) {
            cb0.S();
            if((v4 & 1) == 0 || cb0.B()) {
                js2 = gs.a;
                if((v6 & 16) != 0) {
                    dj4 = null;
                }
                cb0.V(-331760525);
                cD1 = gD.a(Ee.b, cb0);
                cb0.r(false);
                cb0.V(-285850401);
                long v18 = R9.d(35, cb0);
                cb0.r(false);
                cb0.V(0x4008667F);
                long v19 = R9.d(Ee.g, cb0);
                cb0.r(false);
                cb0.V(0xB6D377);
                long v20 = R9.d(Ee.c, cb0);
                cb0.r(false);
                cb0.V(0xAF62CCFF);
                long v21 = R9.d(Ee.e, cb0);
                cb0.r(false);
                de2 = (0x2000 & v6) == 0 ? de0 : new De(7, false, false);
                v16 = v10 & 0xFFFFFF81;
                v15 = v8 & 0x803FFFFF;
                dj6 = null;
                f2 = s1.a;
                v17 = v18;
                v12 = v19;
                v13 = v20;
                v14 = v21;
            }
            else {
                cb0.Q();
                js2 = js0;
                cD1 = cD0;
                v12 = v1;
                v13 = v2;
                v14 = v3;
                f2 = f;
                v15 = v8 & 0x803FFFFF;
                de2 = de0;
                v16 = v10 & 0xFFFFFF81;
                dj6 = dj0;
                v17 = v;
            }
            cb0.s();
            R1.c(zi0, js2, de2, CM.j(cb0, 461081686, new M1(dj4, dj2, dj3, cD1, v17, f2, v12, v13, v14, dj6, ca0)), cb0, v16 >> 3 & 0x380 | (v15 & 14 | 0xC00 | v15 >> 3 & 0x70));
            dj5 = dj6;
            f1 = f2;
            de1 = de2;
            js1 = js2;
            v11 = v17;
        }
        else {
            cb0.Q();
            js1 = js0;
            dj5 = dj0;
            cD1 = cD0;
            v11 = v;
            v12 = v1;
            v13 = v2;
            v14 = v3;
            f1 = f;
            de1 = de0;
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new N1(zi0, ca0, js1, dj5, dj4, dj2, dj3, cD1, v11, v12, v13, v14, f1, de1, v4, v5, v6);
        }
    }

    public static final void c(Zi zi0, js js0, De de0, Ca ca0, cb cb0, int v) {
        cb0.W(0xDFA013ED);
        int v1 = (v & 6) == 0 ? (cb0.h(zi0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (cb0.f(js0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (cb0.f(de0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (cb0.h(ca0) ? 0x800 : 0x400);
        }
        if((v1 & 0x493) != 1170 || !cb0.D()) {
            Wl.d(zi0, de0, CM.j(cb0, 0xD1AB8004, new u1(js0, 1, ca0)), cb0, v1 >> 3 & 0x70 | (v1 & 14 | 0x180));
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Q1(zi0, js0, de0, ca0, v, 0);
        }
    }
}

