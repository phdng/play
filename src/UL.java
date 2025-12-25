import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Ul extends bn implements dj {
    public final int A;
    public static final Ul B;
    public static final Ul C;
    public static final Ul D;
    public static final Ul E;
    public static final Ul F;
    public static final Ul G;
    public static final Ul H;
    public static final Ul I;
    public static final Ul J;
    public static final Ul K;
    public static final Ul L;
    public static final Ul M;
    public static final Ul N;
    public static final Ul O;
    public static final Ul P;
    public static final Ul Q;
    public static final Ul R;
    public static final Ul S;
    public static final Ul T;
    public static final Ul U;
    public static final Ul V;
    public static final Ul W;
    public static final Ul X;
    public static final Ul Y;
    public static final Ul Z;
    public static final Ul a0;
    public static final Ul b0;
    public static final Ul c0;
    public static final Ul d0;
    public static final Ul e0;

    static {
        Ul.B = new Ul(2, 0);
        Ul.C = new Ul(2, 1);
        Ul.D = new Ul(2, 2);
        Ul.E = new Ul(2, 3);
        Ul.F = new Ul(2, 4);
        Ul.G = new Ul(2, 5);
        Ul.H = new Ul(2, 6);
        Ul.I = new Ul(2, 7);
        Ul.J = new Ul(2, 8);
        Ul.K = new Ul(2, 9);
        Ul.L = new Ul(2, 10);
        Ul.M = new Ul(2, 11);
        Ul.N = new Ul(2, 12);
        Ul.O = new Ul(2, 13);
        Ul.P = new Ul(2, 14);
        Ul.Q = new Ul(2, 15);
        Ul.R = new Ul(2, 16);
        Ul.S = new Ul(2, 17);
        Ul.T = new Ul(2, 18);
        Ul.U = new Ul(2, 19);
        Ul.V = new Ul(2, 20);
        Ul.W = new Ul(2, 21);
        Ul.X = new Ul(2, 22);
        Ul.Y = new Ul(2, 23);
        Ul.Z = new Ul(2, 24);
        Ul.a0 = new Ul(2, 25);
        Ul.b0 = new Ul(2, 26);
        Ul.c0 = new Ul(2, 27);
        Ul.d0 = new Ul(2, 28);
        Ul.e0 = new Ul(2, 29);
    }

    public Ul(int v, int v1) {
        this.A = v1;
        super(v);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        switch(this.A) {
            case 0: {
                return ((Rr)object0).M(((Number)object1).intValue());
            }
            case 1: {
                return ((Rr)object0).M(((Number)object1).intValue());
            }
            case 2: {
                return ((Rr)object0).e(((Number)object1).intValue());
            }
            case 3: {
                return ((Rr)object0).P(((Number)object1).intValue());
            }
            case 4: {
                return ((Rr)object0).M(((Number)object1).intValue());
            }
            case 5: {
                return ((Rr)object0).A(((Number)object1).intValue());
            }
            case 6: {
                return ((Rr)object0).e(((Number)object1).intValue());
            }
            case 7: {
                return ((Rr)object0).e(((Number)object1).intValue());
            }
            case 8: {
                return ((Rr)object0).M(((Number)object1).intValue());
            }
            case 9: {
                return ((Rr)object0).M(((Number)object1).intValue());
            }
            case 10: {
                return ((Rr)object0).e(((Number)object1).intValue());
            }
            case 11: {
                return ((Rr)object0).P(((Number)object1).intValue());
            }
            case 12: {
                return ((Rr)object0).M(((Number)object1).intValue());
            }
            case 13: {
                return ((Rr)object0).A(((Number)object1).intValue());
            }
            case 14: {
                return ((Rr)object0).e(((Number)object1).intValue());
            }
            case 15: {
                CA cA0 = (CA)object0;
                return G9.G(new Integer[]{((Uv)((Ko)object1).c.b).g(), ((Uv)((Ko)object1).c.c).g()});
            }
            case 16: {
                CA cA1 = (CA)object0;
                DA dA0 = (DA)((Po)object1).b.getValue();
                if(dA0 != null) {
                    for(Object object2: ((Po)object1).c) {
                        dA0.c(object2);
                    }
                }
                Map map0 = ((Po)object1).a.b();
                return map0.isEmpty() ? null : map0;
            }
            case 17: {
                return ((Rr)object0).e(((Number)object1).intValue());
            }
            case 18: {
                return ((Rr)object0).M(((Number)object1).intValue());
            }
            case 19: {
                return ((Rr)object0).P(((Number)object1).intValue());
            }
            case 20: {
                return ((Rr)object0).A(((Number)object1).intValue());
            }
            case 21: {
                ((ze)object0).I(((Matrix)object1));
                return PJ.a;
            }
            case 22: {
                vc vc0 = (vc)object1;
                return (int)(((Number)object0).intValue() + 1);
            }
            case 23: {
                CA cA2 = (CA)object0;
                ((GA)object1).getClass();
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(((GA)object1).a);
                for(Object object3: ((GA)object1).b.values()) {
                    EA eA0 = (EA)object3;
                    if(eA0.b) {
                        Map map1 = eA0.c.b();
                        Object object4 = eA0.a;
                        if(map1.isEmpty()) {
                            linkedHashMap0.remove(object4);
                        }
                        else {
                            linkedHashMap0.put(object4, map1);
                        }
                    }
                }
                return !linkedHashMap0.isEmpty() ? linkedHashMap0 : null;
            }
            case 24: {
                CA cA3 = (CA)object0;
                return object1;
            }
            case 25: {
                CA cA4 = (CA)object0;
                return ((yB)object1).a.g();
            }
            case 26: {
                if(((List)object0) != null) {
                    ArrayList arrayList0 = new ArrayList(((List)object0));
                    arrayList0.addAll(((List)object1));
                    return arrayList0;
                }
                return (List)object1;
            }
            case 27: {
                PJ pJ2 = (PJ)object1;
                return (PJ)object0;
            }
            case 28: {
                PJ pJ3 = (PJ)object0;
                PJ pJ4 = (PJ)object1;
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            }
            default: {
                PJ pJ0 = (PJ)object0;
                PJ pJ1 = (PJ)object1;
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            }
        }
    }
}

