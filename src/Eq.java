import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.c;
import java.util.List;

public final class Eq implements ej {
    public final Ws A;
    public final int z;

    public Eq(Ws ws0, int v) {
        this.z = v;
        this.A = ws0;
        super();
    }

    public Eq(zM zM0, Ws ws0) {
        this.z = 4;
        super();
        this.A = ws0;
    }

    @Override  // ej
    public final Object j(Object object0, Object object1, Object object2) {
        String s1;
        long v12;
        Ok ok0;
        String s;
        h1 h10 = Xa.a;
        PJ pJ0 = PJ.a;
        Ws ws0 = this.A;
        gs gs0 = gs.a;
        switch(this.z) {
            case 0: {
                A4 a40 = (A4)object0;
                cb cb1 = (cb)object1;
                ((Number)object2).intValue();
                js js2 = a.j(a.i(c.e(gs0, 1.0f), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                cb1.V(0xE32F0E82);
                Ur ur2 = ba.a(e5.c, cb1);
                cb1.V(-1323940314);
                int v8 = cb1.P;
                xw xw2 = cb1.n();
                Ta.i.getClass();
                lb lb1 = Sa.b;
                Ca ca3 = Ik.K(js2);
                cb1.Y();
                if(cb1.O) {
                    cb1.m(lb1);
                }
                else {
                    cb1.k0();
                }
                pl.L(cb1, Sa.e, ur2);
                pl.L(cb1, Sa.d, xw2);
                D2 d23 = Sa.f;
                if(cb1.O || !Jk.j(cb1.L(), v8)) {
                    C4.q(v8, cb1, v8, d23);
                }
                C4.p(0, ca3, new zD(cb1), cb1, 2058660585);
                long v9 = M9.c(((Q9)cb1.k(R9.a)).B, 0.5f);
                CM.d(a.i(gs0, 0.0f, 8.0f, 1), 0.0f, v9, cb1, 6, 2);
                j8 j80 = (j8)ws0.getValue();
                cb1.V(-962020880);
                if(j80 != null) {
                    cb1.V(-962018984);
                    List list0 = j80.a;
                    int v10 = 0;
                    for(Object object3: list0) {
                        if(v10 >= 0) {
                            if(v10 == 0) {
                                s = "Root CA";
                            }
                            else {
                                s = v10 == list0.size() - 1 ? "Leaf Certificate" : "Intermediate CA";
                            }
                            Fr.g(((l8)object3), s, a.i(gs0, 0.0f, 4.0f, 1), cb1, 392);
                            ++v10;
                            continue;
                        }
                        G9.I();
                        throw null;
                    }
                    cb1.r(false);
                }
                C4.s(cb1, false, false, true, false);
                cb1.r(false);
                return pJ0;
            }
            case 1: {
                ca ca4 = (ca)object0;
                cb cb2 = (cb)object1;
                if((((Number)object2).intValue() & 17) == 16 && cb2.D()) {
                    cb2.Q();
                    return pJ0;
                }
                js js3 = a.g(c.e(gs0, 1.0f), 20.0f);
                cb2.V(693286680);
                Ur ur3 = oA.a(e5.a, B1.H, cb2);
                cb2.V(-1323940314);
                int v11 = cb2.P;
                xw xw3 = cb2.n();
                Ta.i.getClass();
                lb lb2 = Sa.b;
                Ca ca5 = Ik.K(js3);
                cb2.Y();
                if(cb2.O) {
                    cb2.m(lb2);
                }
                else {
                    cb2.k0();
                }
                D2 d24 = Sa.e;
                pl.L(cb2, d24, ur3);
                D2 d25 = Sa.d;
                pl.L(cb2, d25, xw3);
                D2 d26 = Sa.f;
                if(cb2.O || !Jk.j(cb2.L(), v11)) {
                    C4.q(v11, cb2, v11, d26);
                }
                C4.p(0, ca5, new zD(cb2), cb2, 2058660585);
                UC uC0 = (UC)ws0.getValue();
                if(uC0 instanceof QC) {
                    ok0 = Pr.q();
                }
                else {
                    if(uC0 instanceof SC) {
                        ok0 = CM.v();
                        goto label_165;
                    }
                    if(uC0 instanceof RC) {
                        ok0 = CM.v();
                    }
                    else if(uC0 instanceof TC) {
                        ok0 = pl.u();
                    }
                    else {
                        throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                    }
                }
            label_165:
                UC uC1 = (UC)ws0.getValue();
                if(uC1 instanceof QC) {
                    cb2.V(971909448);
                    v12 = ((Q9)cb2.k(R9.a)).a;
                    cb2.r(false);
                    goto label_185;
                }
                if(uC1 instanceof SC) {
                    cb2.V(0x39EE3506);
                    v12 = ((Q9)cb2.k(R9.a)).w;
                    cb2.r(false);
                    goto label_185;
                }
                boolean z1 = false;
                if(uC1 instanceof RC) {
                    z1 = true;
                    cb2.V(971915590);
                    v12 = ((Q9)cb2.k(R9.a)).w;
                    cb2.r(false);
                }
                else if(uC1 instanceof TC) {
                    z1 = true;
                    cb2.V(0x39EE4CF1);
                    v12 = ((Q9)cb2.k(R9.a)).s;
                    cb2.r(false);
                }
                if(z1) {
                label_185:
                    Fk.a(ok0, null, c.l(gs0, 32.0f), v12, cb2, 0x1B0, 0);
                    pl.f(cb2, c.o(gs0, 16.0f));
                    cb2.V(0xE32F0E82);
                    Ur ur4 = ba.a(e5.c, cb2);
                    cb2.V(-1323940314);
                    int v13 = cb2.P;
                    xw xw4 = cb2.n();
                    Ca ca6 = Ik.K(gs0);
                    cb2.Y();
                    if(cb2.O) {
                        cb2.m(lb2);
                    }
                    else {
                        cb2.k0();
                    }
                    pl.L(cb2, d24, ur4);
                    pl.L(cb2, d25, xw4);
                    if(cb2.O || !Jk.j(cb2.L(), v13)) {
                        C4.q(v13, cb2, v13, d26);
                    }
                    C4.p(0, ca6, new zD(cb2), cb2, 2058660585);
                    qF qF0 = FJ.a;
                    yI yI0 = ((EJ)cb2.k(qF0)).n;
                    kI.b("Service Status", null, ((Q9)cb2.k(R9.a)).s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI0, cb2, 6, 0, 0xFFFA);
                    UC uC2 = (UC)ws0.getValue();
                    if(uC2 instanceof QC) {
                        s1 = "Connected";
                    }
                    else {
                        if(uC2 instanceof SC) {
                            s1 = "Failed to connect";
                            goto label_218;
                        }
                        if(uC2 instanceof RC) {
                            s1 = "Disconnected";
                        }
                        else if(uC2 instanceof TC) {
                            s1 = "Connecting...";
                        }
                        else {
                            throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                        }
                    }
                label_218:
                    yI yI1 = ((EJ)cb2.k(qF0)).h;
                    kI.b(s1, null, v12, 0L, null, Vi.D, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI1, cb2, 0x30000, 0, 0xFFDA);
                    C4.s(cb2, false, true, false, false);
                    C4.s(cb2, false, true, false, false);
                    return pJ0;
                }
                cb2.V(0x39EE1CF4);
                cb2.r(false);
                throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
            }
            case 2: {
                Qn qn0 = (Qn)object0;
                if((((Number)object2).intValue() & 17) == 16 && ((cb)object1).D()) {
                    ((cb)object1).Q();
                    return pJ0;
                }
                js js4 = c.e(gs0, 1.0f);
                ((cb)object1).V(0x73DC4230);
                n8 n80 = ((cb)object1).L();
                if(n80 == h10) {
                    n80 = new n8(3);
                    ((cb)object1).h0(n80);
                }
                pr pr0 = C4.i(((cb)object1), false, 0x73DC86D9);
                if(pr0 == h10) {
                    pr0 = new pr(ws0, 2);
                    ((cb)object1).h0(pr0);
                }
                ((cb)object1).r(false);
                Pr.a(n80, js4, pr0, ((cb)object1), 438);
                return pJ0;
            }
            case 3: {
                A4 a41 = (A4)object0;
                cb cb3 = (cb)object1;
                ((Number)object2).intValue();
                js js5 = c.e(gs0, 1.0f);
                cb3.V(0xC208DFA5);
                qq qq0 = cb3.L();
                if(qq0 == h10) {
                    qq0 = new qq(ws0, 10);
                    cb3.h0(qq0);
                }
                cb3.r(false);
                js js6 = a.j(a.i(androidx.compose.foundation.a.e(js5, qq0), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                cb3.V(693286680);
                Ur ur5 = oA.a(e5.f, B1.H, cb3);
                cb3.V(-1323940314);
                int v14 = cb3.P;
                xw xw5 = cb3.n();
                Ta.i.getClass();
                lb lb3 = Sa.b;
                Ca ca7 = Ik.K(js6);
                cb3.Y();
                if(cb3.O) {
                    cb3.m(lb3);
                }
                else {
                    cb3.k0();
                }
                pl.L(cb3, Sa.e, ur5);
                pl.L(cb3, Sa.d, xw5);
                D2 d27 = Sa.f;
                if(cb3.O || !Jk.j(cb3.L(), v14)) {
                    C4.q(v14, cb3, v14, d27);
                }
                C4.p(0, ca7, new zD(cb3), cb3, 2058660585);
                yI yI2 = ((EJ)cb3.k(FJ.a)).k;
                kI.b("Attestation Configuration", null, ((Q9)cb3.k(R9.a)).a, 0L, null, Vi.C, null, 0L, null, null, 0L, 0, false, 0, 0, null, yI2, cb3, 0x30006, 0, 0xFFDA);
                Ok ok1 = ((Boolean)ws0.getValue()).booleanValue() ? Ik.w() : pl.w();
                String s2 = ((Boolean)ws0.getValue()).booleanValue() ? "Collapse" : "Expand";
                long v15 = ((Q9)cb3.k(R9.a)).s;
                Fk.a(ok1, s2, c.l(gs0, 24.0f), v15, cb3, 0x180, 0);
                C4.s(cb3, false, true, false, false);
                return pJ0;
            }
            default: {
                ca ca0 = (ca)object0;
                cb cb0 = (cb)object1;
                if((((Number)object2).intValue() & 17) == 16 && cb0.D()) {
                    cb0.Q();
                    return pJ0;
                }
                js js0 = a.h(c.e(gs0, 1.0f), 16.0f, 8.0f);
                cb0.V(693286680);
                Ur ur0 = oA.a(e5.f, B1.H, cb0);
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
                cb0.V(0xC20A5D10);
                long v2 = M9.c(Ik.v(cb0).q, 0.38f);
                cb0.r(false);
                kI.b("Enable debugging", null, v2, 0L, null, Vi.C, null, 0L, null, null, 0L, 0, false, 0, 0, null, eJ0.j, cb0, 0x30006, 0, 0xFFDA);
                EJ eJ1 = Ik.D(cb0);
                cb0.V(0xC20AA590);
                long v3 = M9.c(Ik.v(cb0).s, 0.38f);
                cb0.r(false);
                kI.b("Only available in debug builds", null, v3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, eJ1.l, cb0, 0, 0, 0xFFFA);
                C4.s(cb0, false, true, false, false);
                boolean z = ((Boolean)ws0.getValue()).booleanValue();
                cb0.V(0xE4DE8C61);
                cb0.r(false);
                Q9 q90 = Ik.v(cb0);
                Q9 q91 = Ik.v(cb0);
                Q9 q92 = Ik.v(cb0);
                Q9 q93 = Ik.v(cb0);
                long v4 = M9.c(Ik.v(cb0).q, 0.38f);
                long v5 = M9.c(Ik.v(cb0).q, 0.12f);
                long v6 = M9.c(Ik.v(cb0).q, 0.38f);
                long v7 = M9.c(Ik.v(cb0).q, 0.12f);
                mG.a(z, null, null, null, false, ol.l(q90.a, q91.c, q92.A, q93.r, v4, v5, v6, v7, cb0, 0xCCCC), null, cb0, 0x6000, 76);
                cb0.r(false);
                cb0.r(true);
                cb0.r(false);
                cb0.r(false);
                return pJ0;
            }
        }
    }
}

