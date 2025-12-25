import androidx.compose.ui.draw.a;
import java.util.List;

public final class V2 extends bn implements ej {
    public final int A;
    public static final V2 B;
    public static final V2 C;
    public static final V2 D;
    public static final V2 E;
    public static final V2 F;
    public static final V2 G;
    public static final V2 H;
    public static final V2 I;
    public static final V2 J;
    public static final V2 K;
    public static final V2 L;
    public static final V2 M;
    public static final V2 N;
    public static final V2 O;

    static {
        V2.B = new V2(3, 0);
        V2.C = new V2(3, 1);
        V2.D = new V2(3, 2);
        V2.E = new V2(3, 3);
        V2.F = new V2(3, 4);
        V2.G = new V2(3, 5);
        V2.H = new V2(3, 6);
        V2.I = new V2(3, 7);
        V2.J = new V2(3, 8);
        V2.K = new V2(3, 9);
        V2.L = new V2(3, 10);
        V2.M = new V2(3, 11);
        V2.N = new V2(3, 12);
        V2.O = new V2(3, 13);
    }

    public V2(int v, int v1) {
        this.A = v1;
        super(v);
    }

    @Override  // ej
    public final Object j(Object object0, Object object1, Object object2) {
        Object object3;
        switch(this.A) {
            case 0: {
                ((Number)object2).intValue();
                ((cb)object1).V(0x813A1807);
                long v = ((tI)((cb)object1).k(uI.a)).a;
                gs gs0 = gs.a;
                ((cb)object1).V(0x7B4809DD);
                boolean z = ((cb)object1).e(v);
                U2 u20 = ((cb)object1).L();
                if(z || u20 == Xa.a) {
                    u20 = new U2(v, 0);
                    ((cb)object1).h0(u20);
                }
                ((cb)object1).r(false);
                js js0 = ((js)object0).d(a.b(gs0, u20));
                ((cb)object1).r(false);
                return js0;
            }
            case 1: {
                Sw sw0 = ((Rr)object1).b(((xb)object2).a);
                int v1 = ((Wr)object0).g(x9.a * 2.0f);
                int v2 = sw0.X() - v1;
                int v3 = 0;
                if(v2 < 0) {
                    v2 = 0;
                }
                int v4 = sw0.W() - v1;
                if(v4 >= 0) {
                    v3 = v4;
                }
                o3 o30 = new o3(v1, 0, sw0);
                return ((Wr)object0).T(v2, v3, Kg.z, o30);
            }
            case 2: {
                Sw sw1 = ((Rr)object1).b(((xb)object2).a);
                int v5 = ((Wr)object0).g(x9.a * 2.0f);
                int v6 = sw1.z + v5;
                int v7 = sw1.A + v5;
                o3 o31 = new o3(v5, 1, sw1);
                return ((Wr)object0).T(v6, v7, Kg.z, o31);
            }
            case 3: {
                int v8 = ((Number)object2).intValue();
                if((v8 & 6) == 0) {
                    v8 |= (((cb)object1).f(((KD)object0)) ? 4 : 2);
                }
                if((v8 & 19) == 18 && ((cb)object1).D()) {
                    ((cb)object1).Q();
                    return PJ.a;
                }
                VD.b(((KD)object0), null, false, null, 0L, 0L, 0L, 0L, 0L, ((cb)object1), v8 & 14);
                return PJ.a;
            }
            case 4: {
                return pl.k(((List)object0), D2.e0, Ul.B, ((Number)object1).intValue(), ((Number)object2).intValue(), 1, 2);
            }
            case 5: {
                return pl.k(((List)object0), Ul.C, Ul.D, ((Number)object1).intValue(), ((Number)object2).intValue(), 1, 1);
            }
            case 6: {
                return pl.k(((List)object0), Ul.E, Ul.F, ((Number)object1).intValue(), ((Number)object2).intValue(), 1, 2);
            }
            case 7: {
                return pl.k(((List)object0), Ul.G, Ul.H, ((Number)object1).intValue(), ((Number)object2).intValue(), 1, 1);
            }
            case 8: {
                return pl.k(((List)object0), Ul.I, Ul.J, ((Number)object1).intValue(), ((Number)object2).intValue(), 2, 2);
            }
            case 9: {
                return pl.k(((List)object0), Ul.K, Ul.L, ((Number)object1).intValue(), ((Number)object2).intValue(), 2, 1);
            }
            case 10: {
                return pl.k(((List)object0), Ul.M, Ul.N, ((Number)object1).intValue(), ((Number)object2).intValue(), 2, 2);
            }
            case 11: {
                return pl.k(((List)object0), Ul.O, Ul.P, ((Number)object1).intValue(), ((Number)object2).intValue(), 2, 1);
            }
            case 12: {
                int v9 = ((Wr)object0).g(py.a);
                Sw sw2 = ((Rr)object1).b(Fd.G(((xb)object2).a, 0, v9 * 2));
                int v10 = sw2.A - v9 * 2;
                int v11 = sw2.z;
                o3 o32 = new o3(v9, 2, sw2);
                return ((Wr)object0).T(v11, v10, Kg.z, o32);
            }
            default: {
                ((Number)object2).intValue();
                ((cb)object1).V(-1635067817);
                yl yl0 = yl.z;
                yl yl1 = yl.A;
                if(((XI)object0).a(yl0, yl1)) {
                    object3 = qJ.u0(67, 2, eg.b);
                }
                else if(((XI)object0).a(yl1, yl0) || ((XI)object0).a(yl.B, yl1)) {
                    object3 = new oJ(83, 67, eg.b);
                }
                else {
                    object3 = qJ.n0(0.0f, null, 7);
                }
                ((cb)object1).r(false);
                return object3;
            }
        }
    }
}

