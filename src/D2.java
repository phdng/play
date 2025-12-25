import androidx.compose.ui.node.a;

public final class D2 extends bn implements dj {
    public final int A;
    public static final D2 B;
    public static final D2 C;
    public static final D2 D;
    public static final D2 E;
    public static final D2 F;
    public static final D2 G;
    public static final D2 H;
    public static final D2 I;
    public static final D2 J;
    public static final D2 K;
    public static final D2 L;
    public static final D2 M;
    public static final D2 N;
    public static final D2 O;
    public static final D2 P;
    public static final D2 Q;
    public static final D2 R;
    public static final D2 S;
    public static final D2 T;
    public static final D2 U;
    public static final D2 V;
    public static final D2 W;
    public static final D2 X;
    public static final D2 Y;
    public static final D2 Z;
    public static final D2 a0;
    public static final D2 b0;
    public static final D2 c0;
    public static final D2 d0;
    public static final D2 e0;

    static {
        D2.B = new D2(2, 0);
        D2.C = new D2(2, 1);
        D2.D = new D2(2, 2);
        D2.E = new D2(2, 3);
        D2.F = new D2(2, 4);
        D2.G = new D2(2, 5);
        D2.H = new D2(2, 6);
        D2.I = new D2(2, 7);
        D2.J = new D2(2, 8);
        D2.K = new D2(2, 9);
        D2.L = new D2(2, 10);
        D2.M = new D2(2, 11);
        D2.N = new D2(2, 12);
        D2.O = new D2(2, 13);
        D2.P = new D2(2, 14);
        D2.Q = new D2(2, 15);
        D2.R = new D2(2, 16);
        D2.S = new D2(2, 17);
        D2.T = new D2(2, 18);
        D2.U = new D2(2, 19);
        D2.V = new D2(2, 20);
        D2.W = new D2(2, 21);
        D2.X = new D2(2, 22);
        D2.Y = new D2(2, 23);
        D2.Z = new D2(2, 24);
        D2.a0 = new D2(2, 25);
        D2.b0 = new D2(2, 26);
        D2.c0 = new D2(2, 27);
        D2.d0 = new D2(2, 28);
        D2.e0 = new D2(2, 29);
    }

    public D2(int v, int v1) {
        this.A = v1;
        super(v);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        int v = 0;
        PJ pJ0 = PJ.a;
        switch(this.A) {
            case 0: {
                tC tC0 = ((xC)object0).h();
                DC dC0 = AC.n;
                Float float0 = tC0.z.get(dC0);
                if(float0 == null) {
                    float0 = 0.0f;
                }
                float f = float0.floatValue();
                Float float1 = ((xC)object1).h().z.get(dC0);
                if(float1 == null) {
                    float1 = 0.0f;
                }
                return Float.compare(f, float1.floatValue());
            }
            case 1: {
                UK uK0 = Pr.f(((a)object0));
                uK0.b0 = (bj)object1;
                uK0.C = new TK(uK0, 2);
                uK0.D = true;
                uK0.M.c();
                return pJ0;
            }
            case 2: {
                UK uK1 = Pr.f(((a)object0));
                uK1.c0 = (bj)object1;
                uK1.F = new TK(uK1, 1);
                return pJ0;
            }
            case 3: {
                UK uK2 = Pr.f(((a)object0));
                if(((js)object1) != uK2.G) {
                    uK2.G = (js)object1;
                    N2 n20 = uK2.H;
                    if(n20 != null) {
                        n20.n(((js)object1));
                    }
                }
                return pJ0;
            }
            case 4: {
                UK uK3 = Pr.f(((a)object0));
                if(((se)object1) != uK3.I) {
                    uK3.I = (se)object1;
                    H1 h10 = uK3.J;
                    if(h10 != null) {
                        h10.n(((se)object1));
                    }
                }
                return pJ0;
            }
            case 5: {
                UK uK4 = Pr.f(((a)object0));
                if(((dp)object1) != uK4.K) {
                    uK4.K = (dp)object1;
                    Ik.U(uK4, ((dp)object1));
                }
                return pJ0;
            }
            case 6: {
                UK uK5 = Pr.f(((a)object0));
                if(((VA)object1) != uK5.L) {
                    uK5.L = (VA)object1;
                    Jk.N(uK5, ((VA)object1));
                }
                return pJ0;
            }
            case 7: {
                UK uK6 = Pr.f(((a)object0));
                int v1 = ((jn)object1).ordinal();
                if(v1 != 0) {
                    if(v1 != 1) {
                        throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                    }
                    v = 1;
                }
                uK6.setLayoutDirection(v);
                return pJ0;
            }
            case 8: {
                if(((Qg)object0) == ((Qg)object1) && ((Qg)object1) == Qg.B) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 9: {
                return Pr.z(((((jn)object1) == jn.z ? -1.0f : 1.0f) + 1.0f) * (((float)((Number)object0).intValue()) / 2.0f));
            }
            case 10: {
                return ((String)object0).length() == 0 ? ((hs)object1).toString() : ((String)object0) + ", " + ((hs)object1);
            }
            case 11: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 12: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 13: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 14: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 15: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 16: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 17: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 18: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 19: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                Ok ok0 = Lm.p;
                if(ok0 == null) {
                    Nk nk0 = new Nk("Filled.Close");
                    GE gE0 = new GE(M9.b);
                    aw aw0 = new aw(0);
                    aw0.g(19.0f, 6.41f);
                    aw0.e(17.59f, 5.0f);
                    aw0.e(12.0f, 10.59f);
                    aw0.e(6.41f, 5.0f);
                    aw0.e(5.0f, 6.41f);
                    aw0.e(10.59f, 12.0f);
                    aw0.e(5.0f, 17.59f);
                    aw0.e(6.41f, 19.0f);
                    aw0.e(12.0f, 13.41f);
                    aw0.e(17.59f, 19.0f);
                    aw0.e(19.0f, 17.59f);
                    aw0.e(13.41f, 12.0f);
                    aw0.a();
                    Nk.a(nk0, aw0.a, gE0);
                    ok0 = nk0.b();
                    Lm.p = ok0;
                }
                Fk.a(ok0, Ik.A(0x7F0B0039, ((cb)object0)), null, 0L, ((cb)object0), 0, 12);  // string:m3c_snackbar_dismiss "Dismiss"
                return pJ0;
            }
            case 20: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 21: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                }
                return pJ0;
            }
            case 22: {
                ((Number)object1).intValue();
                ((Ta)object0).getClass();
                return pJ0;
            }
            case 23: {
                ((a)(((Ta)object0))).V(((Ur)object1));
                return pJ0;
            }
            case 24: {
                ((a)(((Ta)object0))).W(((js)object1));
                return pJ0;
            }
            case 25: {
                ((a)(((Ta)object0))).T = (kb)object1;
                ((ww)(((kb)object1))).getClass();
                ((a)(((Ta)object0))).T(((se)CM.A(((ww)(((kb)object1))), mb.e)));
                jn jn0 = (jn)CM.A(((ww)(((kb)object1))), mb.k);
                if(((a)(((Ta)object0))).R != jn0) {
                    ((a)(((Ta)object0))).R = jn0;
                    ((a)(((Ta)object0))).y();
                    a a0 = ((a)(((Ta)object0))).q();
                    if(a0 != null) {
                        a0.w();
                    }
                    ((a)(((Ta)object0))).x();
                }
                QK qK0 = (QK)CM.A(((ww)(((kb)object1))), mb.p);
                if(Jk.j(((a)(((Ta)object0))).S, qK0)) {
                label_172:
                    is is3 = (is)((a)(((Ta)object0))).V.f;
                    if((is3.C & 0x8000) != 0) {
                        while(is3 != null) {
                            if((is3.B & 0x8000) != 0) {
                                bt bt1 = null;
                                is is4 = is3;
                                while(is4 != null) {
                                    if(is4 instanceof ib) {
                                        is is5 = ((is)(((ib)is4))).z;
                                        if(is5.L) {
                                            Lk.X(is5);
                                        }
                                        else {
                                            is5.I = true;
                                        }
                                    }
                                    else if((is4.B & 0x8000) != 0 && is4 instanceof ke) {
                                        is is6 = ((ke)is4).N;
                                        int v3 = 0;
                                        while(is6 != null) {
                                            if((is6.B & 0x8000) != 0) {
                                                ++v3;
                                                if(v3 == 1) {
                                                    is4 = is6;
                                                }
                                                else {
                                                    if(bt1 == null) {
                                                        bt1 = new bt(new is[16]);
                                                    }
                                                    if(is4 != null) {
                                                        bt1.b(is4);
                                                        is4 = null;
                                                    }
                                                    bt1.b(is6);
                                                }
                                            }
                                            is6 = is6.E;
                                        }
                                        if(v3 != 1) {
                                            goto label_204;
                                        }
                                        continue;
                                    }
                                label_204:
                                    is4 = Lm.o(bt1);
                                }
                            }
                            if((is3.C & 0x8000) == 0) {
                                break;
                            }
                            is3 = is3.E;
                        }
                    }
                }
                else {
                    ((a)(((Ta)object0))).S = qK0;
                    is is0 = (is)((a)(((Ta)object0))).V.f;
                    if((is0.C & 16) == 0) {
                        goto label_172;
                    }
                    else {
                        while(true) {
                            if(is0 == null) {
                                goto label_172;
                            }
                            if((is0.B & 16) != 0) {
                                bt bt0 = null;
                                is is1 = is0;
                                while(is1 != null) {
                                    if(is1 instanceof wx) {
                                        ((wx)is1).M();
                                    }
                                    else if((is1.B & 16) != 0 && is1 instanceof ke) {
                                        is is2 = ((ke)is1).N;
                                        int v2 = 0;
                                        while(is2 != null) {
                                            if((is2.B & 16) != 0) {
                                                ++v2;
                                                if(v2 == 1) {
                                                    is1 = is2;
                                                }
                                                else {
                                                    if(bt0 == null) {
                                                        bt0 = new bt(new is[16]);
                                                    }
                                                    if(is1 != null) {
                                                        bt0.b(is1);
                                                        is1 = null;
                                                    }
                                                    bt0.b(is2);
                                                }
                                            }
                                            is2 = is2.E;
                                        }
                                        if(v2 != 1) {
                                            goto label_167;
                                        }
                                        continue;
                                    }
                                label_167:
                                    is1 = Lm.o(bt0);
                                }
                            }
                            if((is0.C & 16) != 0) {
                                is0 = is0.E;
                                continue;
                            }
                            goto label_172;
                        }
                    }
                }
                return pJ0;
            }
            case 26: {
                return ((xc)object0).q(((vc)object1));
            }
            case 27: {
                ((Boolean)object0).booleanValue();
                vc vc0 = (vc)object1;
                return (Boolean)object0;
            }
            case 28: {
                return Boolean.valueOf(Jk.j(object0, object1));
            }
            default: {
                return ((Rr)object0).e(((Number)object1).intValue());
            }
        }
    }
}

