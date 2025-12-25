import androidx.compose.ui.node.a;
import java.util.LinkedHashMap;

public final class Ho extends XF implements dj {
    public final Ko D;
    public final int E;
    public final int F;

    public Ho(Ko ko0, int v, int v1, Pb pb0) {
        this.D = ko0;
        this.E = v;
        this.F = v1;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Ho(this.D, this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Lk.M0(object0);
        this.D.c.c(this.E, this.F);
        this.D.c.d = null;
        ((LinkedHashMap)this.D.p.a).clear();
        this.D.p.b = B1.U;
        a a0 = this.D.m;
        if(a0 != null) {
            a0.j();
        }
        return PJ.a;
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((Ho)this.b(((Pb)object1), ((xB)object0))).f(PJ.a);
        return PJ.a;
    }
}

