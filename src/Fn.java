import androidx.compose.ui.node.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Fn implements JF {
    public float A;
    public float B;
    public final Kn C;
    public jn z;

    public Fn(Kn kn0) {
        this.C = kn0;
        this.z = jn.A;
    }

    @Override  // Vl
    public final boolean B() {
        return this.C.z.W.c == 2 || this.C.z.W.c == 4;
    }

    @Override  // JF
    public final List C(Object object0, dj dj0) {
        Kn kn0 = this.C;
        kn0.e();
        a a0 = kn0.z;
        int v = a0.W.c;
        if(v != 1 && v != 2 && v != 3 && v != 4) {
            throw new IllegalStateException("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap hashMap0 = kn0.F;
        a a1 = hashMap0.get(object0);
        if(a1 == null) {
            a1 = (a)kn0.I.remove(object0);
            if(a1 == null) {
                a1 = kn0.j(object0);
                if(a1 == null) {
                    int v2 = kn0.C;
                    a a2 = new a(2, 0, true);
                    a0.K = true;
                    a0.v(v2, a2);
                    a0.K = false;
                    a1 = a2;
                }
            }
            else {
                int v1 = kn0.N;
                if(v1 <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                kn0.N = v1 - 1;
            }
            hashMap0.put(object0, a1);
        }
        List list0 = a0.o();
        if((kn0.C < 0 || kn0.C >= ((Ys)list0).z.B ? null : ((Ys)list0).get(kn0.C)) != a1) {
            int v3 = ((Ys)a0.o()).z.i(a1);
            int v4 = kn0.C;
            if(v3 < v4) {
                throw new IllegalArgumentException(("Key \"" + object0 + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if(v4 != v3) {
                a0.K = true;
                a0.F(v3, v4, 1);
                a0.K = false;
            }
        }
        ++kn0.C;
        kn0.h(a1, object0, dj0);
        return v == 1 || v == 3 ? a1.l() : a1.k();
    }

    @Override  // Wr
    public final Vr T(int v, int v1, Map map0, bj bj0) {
        if((v & 0xFF000000) != 0 || (0xFF000000 & v1) != 0) {
            throw new IllegalStateException(("Size(" + v + " x " + v1 + ") is out of range. Each dimension must be between 0 and 16777215.").toString());
        }
        return new En(v, v1, map0, this, this.C, bj0);
    }

    @Override  // se
    public final float a() {
        return this.A;
    }

    @Override  // Vl
    public final jn getLayoutDirection() {
        return this.z;
    }

    @Override  // se
    public final float p() {
        return this.B;
    }
}

