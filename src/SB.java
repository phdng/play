import java.util.Map;

public final class Sb implements Nr {
    public final int a;

    public Sb(int v) {
        this.a = v;
        super();
    }

    @Override  // Nr
    public final void a(Li li0, Ct ct0) {
        boolean z;
        switch(this.a) {
            case 0: {
                li0.i();
                int v1 = li0.k();
                ((ME)li0.d).a(' ');
                li0.l(((FI)ct0), v1);
                li0.h(((FI)ct0));
                return;
            }
            case 1: {
                li0.i();
                int v2 = li0.k();
                li0.n(((Tj)ct0));
                Pr.f.b(((r1)li0.c), ((Tj)ct0).f);
                li0.l(((Tj)ct0), v2);
                li0.h(((Tj)ct0));
                return;
            }
            case 2: {
                CE cE0 = (CE)ct0;
                ((ME)li0.d).a(' ');
                return;
            }
            case 3: {
                Rj rj0 = (Rj)ct0;
                li0.i();
                return;
            }
            case 4: {
                t6 t60 = (t6)((Lv)ct0).a;
                if(t60 == null) {
                    z = false;
                }
                else {
                    t6 t61 = (t6)t60.a;
                    z = t61 instanceof xp ? ((xp)t61).f : false;
                }
                if(!z) {
                    li0.i();
                }
                int v3 = li0.k();
                li0.n(((Lv)ct0));
                Pr.h.b(((r1)li0.c), Boolean.valueOf(z));
                li0.l(((Lv)ct0), v3);
                if(!z) {
                    li0.h(((Lv)ct0));
                }
                return;
            }
            case 5: {
                int v4 = li0.k();
                li0.n(((sp)ct0));
                Pr.g.b(((r1)li0.c), ((sp)ct0).f);
                li0.l(((sp)ct0), v4);
                return;
            }
            case 6: {
                int v5 = li0.k();
                li0.n(((DF)ct0));
                li0.l(((DF)ct0), v5);
                return;
            }
            case 7: {
                int v6 = li0.k();
                li0.n(((Bg)ct0));
                li0.l(((Bg)ct0), v6);
                return;
            }
            case 8: {
                li0.i();
                int v7 = li0.k();
                li0.n(((v6)ct0));
                li0.l(((v6)ct0), v7);
                li0.h(((v6)ct0));
                return;
            }
            case 9: {
                int v8 = li0.k();
                ME mE0 = (ME)li0.d;
                mE0.a.append(' ');
                mE0.a.append(((B9)ct0).f);
                mE0.a(' ');
                li0.l(((B9)ct0), v8);
                return;
            }
            case 10: {
                Ub.a(li0, ((sh)ct0).i, ((sh)ct0).j, ((sh)ct0));
                return;
            }
            case 11: {
                Ub.a(li0, null, ((dl)ct0).f, ((dl)ct0));
                return;
            }
            case 12: {
                z6 z60 = (z6)((Map)((r1)((gb)li0.b).e).A).get(Hk.class);
                if(z60 == null) {
                    li0.n(((Hk)ct0));
                    return;
                }
                int v9 = li0.k();
                li0.n(((Hk)ct0));
                int v10 = li0.k();
                ME mE1 = (ME)li0.d;
                if(v9 == v10) {
                    mE1.a('\uFFFC');
                }
                boolean z1 = ((Hk)ct0).a instanceof sp;
                ((h1)((gb)li0.b).d).getClass();
                String s = ((Hk)ct0).f;
                r1 r10 = (r1)li0.c;
                Pr.k.b(r10, s);
                Pr.l.b(r10, Boolean.valueOf(z1));
                Pr.m.b(r10, null);
                Object object0 = z60.a(((gb)li0.b), r10);
                int v11 = mE1.a.length();
                if(v11 > v9 && v9 >= 0 && v11 <= mE1.a.length()) {
                    ME.c(mE1, object0, v9, v11);
                }
                return;
            }
            case 13: {
                int v12 = li0.k();
                li0.n(((Cp)ct0));
                t6 t62 = (t6)((Cp)ct0).a;
                qy qy0 = Pr.c;
                r1 r11 = (r1)li0.c;
                if(t62 instanceof Vu) {
                    int v13 = ((Vu)t62).g;
                    qy0.b(r11, Vb.A);
                    Pr.e.b(r11, v13);
                    ++((Vu)t62).g;
                }
                else {
                    qy0.b(r11, Vb.z);
                    qy qy1 = Pr.d;
                    Ct ct1 = (t6)((Cp)ct0).a;
                    int v14 = 0;
                    while(ct1 != null) {
                        if(ct1 instanceof Cp) {
                            ++v14;
                        }
                        ct1 = ct1.c();
                    }
                    qy1.b(r11, v14);
                }
                li0.l(((Cp)ct0), v12);
                if(((Cp)ct0).e != null) {
                    li0.i();
                }
                return;
            }
            default: {
                li0.i();
                int v = li0.k();
                li0.n(ct0);
                li0.l(ct0, v);
                li0.h(ct0);
            }
        }
    }
}

