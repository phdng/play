import androidx.compose.ui.node.a;

public final class Jn implements GF {
    public final Kn a;
    public final Object b;

    public Jn(Kn kn0, Object object0) {
        this.a = kn0;
        this.b = object0;
    }

    @Override  // GF
    public final void a() {
        Kn kn0 = this.a;
        kn0.e();
        a a0 = (a)kn0.I.remove(this.b);
        if(a0 != null) {
            if(kn0.N <= 0) {
                throw new IllegalStateException("No pre-composed items to dispose");
            }
            a a1 = kn0.z;
            int v = ((Ys)a1.o()).z.i(a0);
            int v1 = ((Ys)a1.o()).z.B;
            int v2 = kn0.N;
            if(v < v1 - v2) {
                throw new IllegalStateException("Item is not in pre-composed item range");
            }
            ++kn0.M;
            kn0.N = v2 - 1;
            int v3 = ((Ys)a1.o()).z.B - kn0.N - kn0.M;
            a1.K = true;
            a1.F(v, v3, 1);
            a1.K = false;
            kn0.d(v3);
        }
    }

    @Override  // GF
    public final void b(long v, int v1) {
        Kn kn0 = this.a;
        a a0 = (a)kn0.I.get(this.b);
        if(a0 != null && a0.B()) {
            int v2 = ((Ys)a0.m()).z.B;
            if(v1 < 0 || v1 >= v2) {
                throw new IndexOutOfBoundsException("Index (" + v1 + ") is out of bound of [0, " + v2 + ')');
            }
            if(a0.C()) {
                throw new IllegalArgumentException("Pre-measure called on node that is not placed");
            }
            kn0.z.K = true;
            ((n2)Wl.P(a0)).u(((a)((Ys)a0.m()).get(v1)), v);
            kn0.z.K = false;
        }
    }

    @Override  // GF
    public final int c() {
        a a0 = (a)this.a.I.get(this.b);
        return a0 == null ? 0 : ((Ys)a0.m()).z.B;
    }
}

