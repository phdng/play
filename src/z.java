import java.io.IOException;
import java.util.Iterator;

public abstract class z extends v implements Iterable {
    public final boolean A;
    public static final b B;
    public final g[] z;

    static {
        z.B = new b(z.class, 18);
    }

    public z() {
        this.z = h.d;
        this.A = true;
    }

    public z(gd gd0) {
        this.z = new g[]{gd0};
        this.A = true;
    }

    public z(h h0, boolean z) {
        g[] arr_g1;
        boolean z1 = false;
        super();
        if(h0 == null) {
            throw new NullPointerException("\'elementVector\' cannot be null");
        }
        if(z) {
            int v = h0.b;
            if(v >= 2) {
                g[] arr_g = new g[v];
                System.arraycopy(h0.a, 0, arr_g, 0, v);
                arr_g1 = arr_g;
                z.t(arr_g1);
            }
            else {
                arr_g1 = h0.d();
            }
        }
        else {
            arr_g1 = h0.d();
        }
        this.z = arr_g1;
        if(z || arr_g1.length < 2) {
            z1 = true;
        }
        this.A = z1;
    }

    public z(boolean z, g[] arr_g) {
        this.z = arr_g;
        this.A = z || arr_g.length < 2;
    }

    public z(g[] arr_g, boolean z) {
        if(arr_g == null) {
            throw new NullPointerException("\'elements\' cannot be null, or contain null");
        }
        boolean z1 = false;
        for(int v = 0; v < arr_g.length; ++v) {
            if(arr_g[v] == null) {
                throw new NullPointerException("\'elements\' cannot be null, or contain null");
            }
        }
        g[] arr_g1 = h.b(arr_g);
        if(z && arr_g1.length >= 2) {
            z.t(arr_g1);
        }
        this.z = arr_g1;
        if(z || arr_g1.length < 2) {
            z1 = true;
        }
        this.A = z1;
    }

    @Override  // v
    public final int hashCode() {
        g[] arr_g = this.z;
        int v = arr_g.length;
        int v1;
        for(v1 = v + 1; true; v1 += arr_g[v].d().hashCode()) {
            --v;
            if(v < 0) {
                break;
            }
        }
        return v1;
    }

    @Override  // v
    public final boolean i(v v0) {
        if(!(v0 instanceof z)) {
            return false;
        }
        if(((z)v0).z.length != this.z.length) {
            return false;
        }
        hd hd0 = (hd)this.p();
        hd hd1 = (hd)((z)v0).p();
        for(int v1 = 0; v1 < this.z.length; ++v1) {
            v v2 = hd0.z[v1].d();
            v v3 = hd1.z[v1].d();
            if(v2 != v3 && !v2.i(v3)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final Iterator iterator() {
        return new o5(h.b(this.z));
    }

    @Override  // v
    public final boolean k() {
        return true;
    }

    @Override  // v
    public v p() {
        g[] arr_g = this.z;
        if(!this.A) {
            arr_g = (g[])arr_g.clone();
            z.t(arr_g);
        }
        v v0 = new hd(true, arr_g);  // initializer: Lz;-><init>(Z[Lg;)V
        v0.C = -1;
        return v0;
    }

    @Override  // v
    public v q() {
        return new vd(this.A, this.z);
    }

    public static byte[] r(g g0) {
        try {
            return g0.d().h();
        }
        catch(IOException unused_ex) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static boolean s(byte[] arr_b, byte[] arr_b1) {
        int v = arr_b[0] & -33;
        int v1 = arr_b1[0] & -33;
        if(v != v1) {
            return v < v1;
        }
        int v2 = Math.min(arr_b.length, arr_b1.length);
        for(int v3 = 1; v3 < v2 - 1; ++v3) {
            int v4 = arr_b[v3];
            int v5 = arr_b1[v3];
            if(v4 != v5) {
                return (v4 & 0xFF) < (v5 & 0xFF);
            }
        }
        return (arr_b[v2 - 1] & 0xFF) <= (arr_b1[v2 - 1] & 0xFF);
    }

    public static void t(g[] arr_g) {
        if(arr_g.length < 2) {
            return;
        }
        g g0 = arr_g[0];
        g g1 = arr_g[1];
        byte[] arr_b = z.r(g0);
        byte[] arr_b1 = z.r(g1);
        if(z.s(arr_b1, arr_b)) {
            g g2 = g1;
            g1 = g0;
            g0 = g2;
            byte[] arr_b2 = arr_b1;
            arr_b1 = arr_b;
            arr_b = arr_b2;
        }
        for(int v = 2; v < arr_g.length; ++v) {
            g g3 = arr_g[v];
            byte[] arr_b3 = z.r(g3);
            if(z.s(arr_b1, arr_b3)) {
                arr_g[v - 2] = g0;
                g0 = g1;
                arr_b = arr_b1;
                g1 = g3;
                arr_b1 = arr_b3;
            }
            else if(z.s(arr_b, arr_b3)) {
                arr_g[v - 2] = g0;
                g0 = g3;
                arr_b = arr_b3;
            }
            else {
                int v1;
                for(v1 = v - 1; v1 - 1 > 0; --v1) {
                    g g4 = arr_g[v1 - 2];
                    if(z.s(z.r(g4), arr_b3)) {
                        break;
                    }
                    arr_g[v1 - 1] = g4;
                }
                arr_g[v1 - 1] = g3;
            }
        }
        arr_g[arr_g.length - 2] = g0;
        arr_g[arr_g.length - 1] = g1;
    }

    @Override
    public final String toString() {
        g[] arr_g = this.z;
        if(arr_g.length == 0) {
            return "[]";
        }
        StringBuffer stringBuffer0 = new StringBuffer("[");
        int v = 0;
        while(true) {
            stringBuffer0.append(arr_g[v]);
            ++v;
            if(v >= arr_g.length) {
                break;
            }
            stringBuffer0.append(", ");
        }
        stringBuffer0.append(']');
        return stringBuffer0.toString();
    }
}

