import android.view.View;

public abstract class Gp {
    public static final Rf a;

    static {
        Gp.a = qJ.y(lb.P);
    }

    public static eL a(cb cb0) {
        cb0.V(0xDD2E61C8);
        eL eL0 = (eL)cb0.k(Gp.a);
        if(eL0 == null) {
            eL0 = Lk.z0(((View)cb0.k(P2.f)));
        }
        cb0.r(false);
        return eL0;
    }
}

