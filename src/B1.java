public final class B1 implements Jc, K6, LF, Zn, fl, go, nE, wc {
    public static final o6 A;
    public static final o6 B;
    public static final o6 C;
    public static final o6 D;
    public static final o6 E;
    public static final o6 F;
    public static final n6 G;
    public static final n6 H;
    public static final n6 I;
    public static final m6 J;
    public static final m6 K;
    public static final m6 L;
    public static final B1 M;
    public static final B1 N;
    public static final B1 O;
    public static final B1 P;
    public static final B1 Q;
    public static final B1 R;
    public static final B1 S;
    public static final B1 T;
    public static final B1 U;
    public static final B1 V;
    public static final B1 W;
    public static final B1 X;
    public static final B1 Y;
    public static final B1 Z;
    public static final B1 a0;
    public static final B1 b0;
    public static final B1 c0;
    public static final B1 d0;
    public static final B1 e0;
    public static final Y9 f0;
    public static final Y9 g0;
    public static final Y9 h0;
    public static final Y9 i0;
    public static final B1 j0;
    public static final B1 k0;
    public static final B1 l0;
    public static final B1 m0;
    public static final B1 n0;
    public static final Y9 o0;
    public static final PL p0;
    public final int z;

    static {
        B1.A = new o6(-1.0f, -1.0f);
        B1.B = new o6(0.0f, -1.0f);
        B1.C = new o6(1.0f, -1.0f);
        B1.D = new o6(-1.0f, 0.0f);
        B1.E = new o6(0.0f, 0.0f);
        B1.F = new o6(0.0f, 1.0f);
        B1.G = new n6(-1.0f);
        B1.H = new n6(0.0f);
        B1.I = new n6(1.0f);
        B1.J = new m6(-1.0f);
        B1.K = new m6(0.0f);
        B1.L = new m6(1.0f);
        B1.M = new B1(1);
        B1.N = new B1(2);
        B1.O = new B1(3);
        B1.P = new B1(4);
        B1.Q = new B1(5);
        B1.R = new B1(6);
        B1.S = new B1(7);
        B1.T = new B1(8);
        B1.U = new B1(9);
        B1.V = new B1(10);
        B1.W = new B1(11);
        B1.X = new B1(12);
        B1.Y = new B1(13);
        B1.Z = new B1(14);
        B1.a0 = new B1(15);
        B1.b0 = new B1(16);
        B1.c0 = new B1(17);
        B1.d0 = new B1(18);
        B1.e0 = new B1(19);
        B1.f0 = new Y9(3);
        B1.g0 = new Y9(4);
        B1.h0 = new Y9(5);
        B1.i0 = new Y9(6);
        B1.j0 = new B1(21);
        B1.k0 = new B1(23);
        B1.l0 = new B1(25);
        B1.m0 = new B1(26);
        B1.n0 = new B1(27);
        B1.o0 = new Y9(8);
        B1.p0 = new PL();  // initializer: Ljava/lang/Object;-><init>()V
    }

    public B1(int v) {
        this.z = v;
        super();
    }

    @Override  // nE
    public boolean a(Object object0, Object object1) {
        switch(this.z) {
            case 13: {
                return false;
            }
            case 17: {
                return object0 == object1;
            }
            default: {
                return Jk.j(object0, object1);
            }
        }
    }

    @Override  // Zn
    public int b(Object object0) {
        return -1;
    }

    @Override  // LF
    public void c(KF kF0) {
        kF0.clear();
    }

    @Override  // go
    public void cancel() {
    }

    @Override  // fl
    public void d(xn xn0) {
        xn0.b();
    }

    @Override  // K6
    public long e(oj oj0, int v) {
        if(this.z != 18) {
            return ((oI)oj0.e).n(v);
        }
        String s = ((oI)oj0.e).a.a.a;
        return Lk.c(cl.y(s, v), cl.x(s, v));
    }

    @Override  // LF
    public boolean f(Object object0, Object object1) {
        return false;
    }

    public void g(yl yl0, long v, long v1, vB vB0, boolean z, Ca ca0, cb cb0, int v2) {
        float f5;
        float f4;
        float f3;
        float f2;
        float f1;
        cb0.W(0xC4AFCC40);
        int v3 = (v2 & 6) == 0 ? (cb0.f(yl0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (cb0.e(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (cb0.e(v1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (cb0.h(vB0) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (cb0.g(z) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (cb0.h(ca0) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !cb0.D()) {
            bJ bJ0 = cl.T(yl0, "TextFieldInputState", cb0, v3 & 14 | 0x30, 0);
            cb0.V(0xB03404EB);
            pJ pJ0 = iK.a;
            cb0.V(0xF77F2E11);
            yl yl1 = (yl)bJ0.b();
            cb0.V(240378898);
            float f = 0.0f;
            switch(yl1.ordinal()) {
                case 1: {
                    f1 = 0.0f;
                    break;
                }
                case 0: 
                case 2: {
                    f1 = 1.0f;
                    break;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            cb0.r(false);
            Float float0 = f1;
            Wv wv0 = bJ0.c;
            yl yl2 = (yl)wv0.getValue();
            cb0.V(240378898);
            int v4 = yl2.ordinal();
            switch(v4) {
                case 0: {
                    f2 = 1.0f;
                    break;
                }
                case 1: {
                    f2 = 0.0f;
                    break;
                }
                default: {
                    if(v4 != 2) {
                        throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                    }
                    f2 = 1.0f;
                }
            }
            cb0.r(false);
            bJ0.c();
            cb0.V(0xFFB748AE);
            oJ oJ0 = qJ.u0(150, 6, null);
            cb0.r(false);
            YI yI0 = cl.r(bJ0, float0, f2, oJ0, pJ0, cb0);
            cb0.r(false);
            cb0.r(false);
            V2 v20 = V2.O;
            cb0.V(0xB03404EB);
            cb0.V(0xF77F2E11);
            yl yl3 = (yl)bJ0.b();
            cb0.V(2067512179);
            switch(yl3.ordinal()) {
                case 0: {
                    f3 = 1.0f;
                    break;
                }
                case 1: {
                    f3 = z ? 0.0f : 1.0f;
                    break;
                }
                case 2: {
                    f3 = 0.0f;
                    break;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            cb0.r(false);
            Float float1 = f3;
            yl yl4 = (yl)wv0.getValue();
            cb0.V(2067512179);
            switch(yl4.ordinal()) {
                case 0: {
                    f4 = 1.0f;
                    break;
                }
                case 1: {
                    f4 = z ? 0.0f : 1.0f;
                    break;
                }
                case 2: {
                    f4 = 0.0f;
                    break;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            cb0.r(false);
            YI yI1 = cl.r(bJ0, float1, f4, ((Dh)v20.j(bJ0.c(), cb0, 0)), pJ0, cb0);
            cb0.r(false);
            cb0.r(false);
            cb0.V(0xB03404EB);
            cb0.V(0xF77F2E11);
            yl yl5 = (yl)bJ0.b();
            cb0.V(0x58F519);
            switch(yl5.ordinal()) {
                case 1: {
                    f5 = z ? 0.0f : 1.0f;
                    break;
                }
                case 0: 
                case 2: {
                    f5 = 1.0f;
                    break;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            cb0.r(false);
            Float float2 = f5;
            yl yl6 = (yl)wv0.getValue();
            cb0.V(0x58F519);
            switch(yl6.ordinal()) {
                case 1: {
                    if(!z) {
                        f = 1.0f;
                    }
                    break;
                }
                case 0: 
                case 2: {
                    f = 1.0f;
                    break;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            cb0.r(false);
            bJ0.c();
            cb0.V(1189967029);
            oJ oJ1 = qJ.u0(150, 6, null);
            cb0.r(false);
            YI yI2 = cl.r(bJ0, float2, f, oJ1, pJ0, cb0);
            cb0.r(false);
            cb0.r(false);
            cb0.V(0x8C629A81);
            yl yl7 = (yl)wv0.getValue();
            cb0.V(0xA87F16F2);
            int[] arr_v = XH.a;
            long v5 = arr_v[yl7.ordinal()] == 1 ? v : v1;
            cb0.r(false);
            S9 s90 = M9.g(v5);
            cb0.V(0x44FAF204);
            boolean z1 = cb0.f(s90);
            pJ pJ1 = cb0.L();
            g2 g20 = g2.U;
            h1 h10 = Xa.a;
            if(z1 || pJ1 == h10) {
                pJ pJ2 = new pJ(g20, new H1(6, s90));
                cb0.h0(pJ2);
                pJ1 = pJ2;
            }
            cb0.r(false);
            cb0.V(0xF77F2E11);
            yl yl8 = (yl)bJ0.b();
            cb0.V(0xA87F16F2);
            long v6 = arr_v[yl8.ordinal()] == 1 ? v : v1;
            cb0.r(false);
            M9 m90 = new M9(v6);
            yl yl9 = (yl)wv0.getValue();
            cb0.V(0xA87F16F2);
            long v7 = arr_v[yl9.ordinal()] == 1 ? v : v1;
            cb0.r(false);
            M9 m91 = new M9(v7);
            bJ0.c();
            cb0.V(0x79B57B07);
            oJ oJ2 = qJ.u0(150, 6, null);
            cb0.r(false);
            YI yI3 = cl.r(bJ0, m90, m91, oJ2, pJ1, cb0);
            cb0.r(false);
            cb0.r(false);
            int v8 = v3 & 0x1C00 | 0x180;
            cb0.V(0x8C629A81);
            S9 s91 = M9.g(((M9)vB0.j(wv0.getValue(), cb0, ((int)(v8 >> 6 & 0x70)))).a);
            cb0.V(0x44FAF204);
            boolean z2 = cb0.f(s91);
            pJ pJ3 = cb0.L();
            if(z2 || pJ3 == h10) {
                pJ3 = new pJ(g20, new H1(6, s91));
                cb0.h0(pJ3);
            }
            cb0.r(false);
            cb0.V(0xF77F2E11);
            int v9 = (v8 << 3 & 0xE000 | 0xC40) >> 9 & 0x70;
            Object object0 = vB0.j(bJ0.b(), cb0, v9);
            Object object1 = vB0.j(wv0.getValue(), cb0, v9);
            bJ0.c();
            cb0.V(766065458);
            oJ oJ3 = qJ.u0(150, 6, null);
            cb0.r(false);
            YI yI4 = cl.r(bJ0, object0, object1, oJ3, pJ3, cb0);
            cb0.r(false);
            cb0.r(false);
            ca0.m(((Number)yI0.G.getValue()).floatValue(), new M9(((M9)yI3.G.getValue()).a), new M9(((M9)yI4.G.getValue()).a), ((Number)yI1.G.getValue()).floatValue(), ((Number)yI2.G.getValue()).floatValue(), cb0, ((int)(v3 & 0x70000)));
        }
        else {
            cb0.Q();
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new WH(this, yl0, v, v1, vB0, z, ca0, v2);
        }
    }

    public static bI h(j7 j70, float f) {
        bI bI0 = aI.a;
        if(j70 != null) {
            if(!(j70 instanceof GE)) {
                goto label_8;
            }
            long v = ((GE)j70).a;
            if(!Float.isNaN(f) && f < 1.0f) {
                v = M9.c(v, M9.e(v) * f);
            }
            if(v != M9.h) {
                return new aa(v);
            label_8:
                if(!(j70 instanceof YC)) {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
                return new l7(((YC)j70), f);
            }
        }
        return bI0;
    }

    @Override
    public String toString() {
        switch(this.z) {
            case 13: {
                return "NeverEqualPolicy";
            }
            case 17: {
                return "ReferentialEqualityPolicy";
            }
            case 21: {
                return "StructuralEqualityPolicy";
            }
            default: {
                return super.toString();
            }
        }
    }
}

