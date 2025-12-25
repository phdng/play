import androidx.compose.ui.node.a;
import java.util.ArrayList;

public final class Du extends Su {
    public final int c;
    public static final Du d;
    public static final Du e;
    public static final Du f;

    static {
        Du.d = new Du(1, 2, 0);
        Du.e = new Du(1, 1, 1);
        Du.f = new Du(1, 1, 2);
    }

    public Du(int v, int v1, int v2) {
        this.c = v2;
        super(v, v1);
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        switch(this.c) {
            case 0: {
                Object object2 = ((Zi)oj0.d(0)).c();
                J1 j10 = (J1)oj0.d(1);
                j10.getClass();
                eD0.K(eD0.c(j10), object2);
                x40.getClass();
                a a0 = (a)object2;
                x40.f(object2);
                return;
            }
            case 1: {
                J1 j11 = (J1)oj0.d(0);
                int v1 = oj0.c(0);
                x40.s();
                j11.getClass();
                Object object3 = eD0.v(eD0.c(j11));
                x40.getClass();
                ((a)x40.c).v(v1, ((a)object3));
                return;
            }
            default: {
                Object object0 = oj0.d(0);
                int v = oj0.c(0);
                if(object0 instanceof ez) {
                    ((ArrayList)gb0.b).add(((ez)object0).a);
                }
                Object object1 = eD0.B(eD0.r, v, object0);
                if(object1 instanceof ez) {
                    ((ArrayList)gb0.c).add(((ez)object1).a);
                    return;
                }
                if(object1 instanceof Ky) {
                    hb hb0 = ((Ky)object1).b;
                    if(hb0 != null) {
                        hb0.u();
                    }
                    ((Ky)object1).b = null;
                    ((Ky)object1).f = null;
                    ((Ky)object1).g = null;
                }
            }
        }
    }

    @Override  // Su
    public final String b(int v) {
        switch(this.c) {
            case 0: {
                return Lk.u0(v, 0) ? "insertIndex" : super.b(v);
            }
            case 1: {
                return Lk.u0(v, 0) ? "insertIndex" : super.b(v);
            }
            default: {
                return Lk.u0(v, 0) ? "groupSlotIndex" : super.b(v);
            }
        }
    }

    @Override  // Su
    public final String c(int v) {
        switch(this.c) {
            case 0: {
                if(cl.v(v, 0)) {
                    return "factory";
                }
                return cl.v(v, 1) ? "groupAnchor" : super.c(v);
            }
            case 1: {
                return cl.v(v, 0) ? "groupAnchor" : super.c(v);
            }
            default: {
                return cl.v(v, 0) ? "value" : super.c(v);
            }
        }
    }
}

