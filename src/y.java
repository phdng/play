import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

public abstract class y extends v implements Iterable {
    public static final b A;
    public g[] z;

    static {
        y.A = new b(y.class, 17);
    }

    public y() {
        this.z = h.d;
    }

    public y(h h0) {
        if(h0 == null) {
            throw new NullPointerException("\'elementVector\' cannot be null");
        }
        this.z = h0.d();
    }

    public y(v v0) {
        if(v0 == null) {
            throw new NullPointerException("\'element\' cannot be null");
        }
        this.z = new g[]{v0};
    }

    public y(g[] arr_g) {
        this.z = arr_g;
    }

    public abstract z A();

    @Override  // v
    public int hashCode() {
        int v = this.z.length;
        int v1;
        for(v1 = v + 1; true; v1 = v1 * 0x101 ^ this.z[v].d().hashCode()) {
            --v;
            if(v < 0) {
                break;
            }
        }
        return v1;
    }

    @Override  // v
    public final boolean i(v v0) {
        if(!(v0 instanceof y)) {
            return false;
        }
        int v1 = this.size();
        if(((y)v0).size() != v1) {
            return false;
        }
        for(int v2 = 0; v2 < v1; ++v2) {
            v v3 = this.z[v2].d();
            v v4 = ((y)v0).z[v2].d();
            if(v3 != v4 && !v3.i(v4)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Iterator iterator() {
        return new o5(this.z);
    }

    @Override  // v
    public final boolean k() {
        return true;
    }

    @Override  // v
    public v p() {
        v v0 = new gd(this.z);  // initializer: Ly;-><init>([Lg;)V
        v0.B = -1;
        return v0;
    }

    @Override  // v
    public v q() {
        v v0 = new ud(this.z);  // initializer: Ly;-><init>([Lg;)V
        v0.B = -1;
        return v0;
    }

    public final c[] r() {
        int v = this.size();
        c[] arr_c = new c[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_c[v1] = c.t(this.z[v1]);
        }
        return arr_c;
    }

    public final s[] s() {
        int v = this.size();
        s[] arr_s = new s[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_s[v1] = s.r(this.z[v1]);
        }
        return arr_s;
    }

    public int size() {
        return this.z.length;
    }

    public static y t(C c0, boolean z) {
        return (y)y.A.k(c0, z);
    }

    @Override
    public final String toString() {
        int v = this.size();
        if(v == 0) {
            return "[]";
        }
        StringBuffer stringBuffer0 = new StringBuffer("[");
        int v1 = 0;
        while(true) {
            stringBuffer0.append(this.z[v1]);
            ++v1;
            if(v1 >= v) {
                break;
            }
            stringBuffer0.append(", ");
        }
        stringBuffer0.append(']');
        return stringBuffer0.toString();
    }

    public static y u(Object object0) {
        if(object0 != null && !(object0 instanceof y)) {
            if(object0 instanceof g) {
                v v0 = ((g)object0).d();
                if(v0 instanceof y) {
                    return (y)v0;
                }
            }
            else if(object0 instanceof byte[]) {
                try {
                    return (y)y.A.h(((byte[])object0));
                }
                catch(IOException iOException0) {
                    throw new IllegalArgumentException("failed to construct sequence from byte[]: " + iOException0.getMessage());
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + object0.getClass().getName());
        }
        return (y)object0;
    }

    public g v(int v) {
        return this.z[v];
    }

    public Enumeration w() {
        return new x(this);
    }

    public abstract c x();

    public abstract Wc y();

    public abstract s z();
}

