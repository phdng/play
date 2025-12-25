import androidx.compose.ui.node.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Dn implements JF, Wr {
    public final Kn A;
    public final Fn z;

    public Dn(Kn kn0) {
        this.A = kn0;
        this.z = kn0.G;
    }

    @Override  // Vl
    public final boolean B() {
        return this.z.B();
    }

    @Override  // JF
    public final List C(Object object0, dj dj0) {
        Kn kn0 = this.A;
        a a0 = (a)kn0.F.get(object0);
        List list0 = a0 == null ? null : a0.l();
        if(list0 != null) {
            return list0;
        }
        bt bt0 = kn0.L;
        int v = bt0.B;
        int v1 = kn0.D;
        if(v < v1) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        if(v == v1) {
            bt0.b(object0);
        }
        else {
            bt0.o(v1, object0);
        }
        ++kn0.D;
        HashMap hashMap0 = kn0.I;
        if(!hashMap0.containsKey(object0)) {
            GF gF0 = kn0.g(object0, dj0);
            kn0.K.put(object0, gF0);
            a a1 = kn0.z;
            if(a1.W.c == 3) {
                a1.L(true);
            }
            else {
                a.M(a1, true, 2);
            }
        }
        a a2 = (a)hashMap0.get(object0);
        if(a2 != null) {
            List list1 = a2.W.o.h0();
            int v2 = ((Ys)list1).z.B;
            for(int v3 = 0; v3 < v2; ++v3) {
                ((An)((Ys)list1).get(v3)).d0.b = true;
            }
            return list1;
        }
        return Jg.z;
    }

    @Override  // se
    public final long G(long v) {
        return this.z.G(v);
    }

    @Override  // se
    public final long I(float f) {
        return this.z.I(f);
    }

    @Override  // se
    public final long L(long v) {
        return this.z.L(v);
    }

    @Override  // se
    public final float O(float f) {
        return this.z.a() * f;
    }

    @Override  // se
    public final float Q(long v) {
        return this.z.Q(v);
    }

    @Override  // Wr
    public final Vr T(int v, int v1, Map map0, bj bj0) {
        return this.z.T(v, v1, map0, bj0);
    }

    @Override  // se
    public final float a() {
        return this.z.A;
    }

    @Override  // se
    public final long e0(float f) {
        return this.z.e0(f);
    }

    @Override  // se
    public final int g(float f) {
        return this.z.g(f);
    }

    @Override  // Vl
    public final jn getLayoutDirection() {
        return this.z.z;
    }

    @Override  // se
    public final float k0(int v) {
        return this.z.k0(v);
    }

    @Override  // se
    public final float l0(long v) {
        return this.z.l0(v);
    }

    @Override  // se
    public final float n0(float f) {
        return f / this.z.a();
    }

    @Override  // se
    public final float p() {
        return this.z.B;
    }
}

