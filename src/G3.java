import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager.LayoutParams;
import androidx.compose.ui.layout.a;
import java.util.UUID;

public abstract class G3 {
    public static final Rf a;

    static {
        G3.a = qJ.y(o1.J);
    }

    public static final void a(Kj kj0, Zi zi0, Dx dx0, Ca ca0, cb cb0, int v) {
        Zi zi1;
        cb0.W(-830247068);
        int v1 = (v & 14) == 0 ? (cb0.f(kj0) ? 4 : 2) | v : v;
        int v2 = (v & 0x380) == 0 ? v1 | 0x30 | (cb0.f(dx0) ? 0x100 : 0x80) : v1 | 0x30;
        if((v & 0x1C00) == 0) {
            v2 |= (cb0.h(ca0) ? 0x800 : 0x400);
        }
        if((v2 & 5851) != 1170 || !cb0.D()) {
            Object object0 = cb0.k(P2.f);
            Object object1 = cb0.k(mb.e);
            Object object2 = cb0.k(G3.a);
            Object object3 = cb0.k(mb.k);
            ab ab0 = Fd.I(cb0);
            Ws ws0 = ol.K(ca0, cb0);
            Object object4 = Ik.O(new Object[0], null, o1.K, cb0, 6);
            cb0.V(0xE2A708A4);
            Bx bx0 = cb0.L();
            if(bx0 == Xa.a) {
                Bx bx1 = new Bx(null, dx0, ((View)object0), ((se)object1), kj0, ((UUID)object4));
                Ca ca1 = new Ca(0x4DA88F2F, true, new u1(bx1, 2, ws0));
                bx1.h(ab0);
                bx1.S.setValue(ca1);
                bx1.T = true;
                cb0.h0(bx1);
                bx0 = bx1;
            }
            cb0.r(false);
            qJ.e(bx0, new A3(bx0, null, dx0, ((String)object2), ((jn)object3)), cb0);
            qJ.i(new Y2(bx0, null, dx0, ((String)object2), ((jn)object3)), cb0);
            qJ.e(kj0, new N2(bx0, 1, kj0), cb0);
            qJ.f(cb0, new C3(bx0, null), bx0);
            D3 d30 = new D3(bx0, 0);
            js js0 = a.d(gs.a, d30);
            E3 e30 = new E3(bx0, ((jn)object3));
            cb0.V(-1323940314);
            int v3 = cb0.P;
            xw xw0 = cb0.n();
            Ta.i.getClass();
            lb lb0 = Sa.b;
            Ca ca2 = Ik.K(js0);
            cb0.Y();
            if(cb0.O) {
                cb0.m(lb0);
            }
            else {
                cb0.k0();
            }
            pl.L(cb0, Sa.e, e30);
            pl.L(cb0, Sa.d, xw0);
            D2 d20 = Sa.f;
            if(cb0.O || !Jk.j(cb0.L(), v3)) {
                C4.q(v3, cb0, v3, d20);
            }
            C4.p(0, ca2, new zD(cb0), cb0, 2058660585);
            cb0.r(false);
            cb0.r(true);
            cb0.r(false);
            zi1 = null;
        }
        else {
            cb0.Q();
            zi1 = zi0;
        }
        Ky ky0 = cb0.v();
        if(ky0 != null) {
            ky0.d = new Q1(kj0, zi1, dx0, ca0, v);
        }
    }

    public static final boolean b(View view0) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getRootView().getLayoutParams();
        WindowManager.LayoutParams windowManager$LayoutParams0 = viewGroup$LayoutParams0 instanceof WindowManager.LayoutParams ? ((WindowManager.LayoutParams)viewGroup$LayoutParams0) : null;
        return windowManager$LayoutParams0 != null && (windowManager$LayoutParams0.flags & 0x2000) != 0;
    }
}

