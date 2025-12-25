import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public abstract class c extends v implements B, d {
    public static final b A;
    public static final char[] B;
    public final byte[] z;

    static {
        c.A = new b(c.class, 1);
        c.B = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public c(byte[] arr_b, int v) {
        if(arr_b == null) {
            throw new NullPointerException("\'data\' cannot be null");
        }
        if(arr_b.length == 0 && v != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if(v > 7 || v < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        byte[] arr_b1 = new byte[arr_b.length + 1];
        System.arraycopy(arr_b, 0, arr_b1, 1, arr_b.length);
        arr_b1[0] = (byte)v;
        this.z = arr_b1;
    }

    public c(byte[] arr_b, boolean z) {
        if(z) {
            if(arr_b == null) {
                throw new NullPointerException("\'contents\' cannot be null");
            }
            if(arr_b.length < 1) {
                throw new IllegalArgumentException("\'contents\' cannot be empty");
            }
            int v = arr_b[0] & 0xFF;
            if(v > 0) {
                if(arr_b.length < 2) {
                    throw new IllegalArgumentException("zero length data with non-zero pad bits");
                }
                if(v > 7) {
                    throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                }
            }
        }
        this.z = arr_b;
    }

    @Override  // Vk
    public final v a() {
        return this;
    }

    @Override  // d
    public final InputStream b() {
        return new ByteArrayInputStream(this.z, 1, this.z.length - 1);
    }

    @Override  // B
    public final String e() {
        byte[] arr_b;
        try {
            arr_b = this.g();
        }
        catch(IOException iOException0) {
            throw new u("Internal error encoding BitString: " + iOException0.getMessage(), iOException0, 0);
        }
        StringBuffer stringBuffer0 = new StringBuffer(arr_b.length * 2 + 1);
        stringBuffer0.append('#');
        for(int v = 0; v != arr_b.length; ++v) {
            int v1 = arr_b[v];
            stringBuffer0.append(c.B[v1 >>> 4 & 15]);
            stringBuffer0.append(c.B[v1 & 15]);
        }
        return stringBuffer0.toString();
    }

    @Override  // d
    public final int f() {
        return this.z[0] & 0xFF;
    }

    @Override  // v
    public final int hashCode() {
        byte[] arr_b = this.z;
        if(arr_b.length < 2) {
            return 1;
        }
        int v = arr_b.length - 1;
        int v1 = (byte)(0xFF << (arr_b[0] & 0xFF) & arr_b[v]);
        int v2;
        for(v2 = arr_b.length; true; v2 = v2 * 0x101 ^ arr_b[v]) {
            --v;
            if(v < 0) {
                break;
            }
        }
        return v2 * 0x101 ^ v1;
    }

    @Override  // v
    public final boolean i(v v0) {
        if(!(v0 instanceof c)) {
            return false;
        }
        byte[] arr_b = ((c)v0).z;
        byte[] arr_b1 = this.z;
        if(arr_b.length != arr_b1.length) {
            return false;
        }
        if(arr_b1.length == 1) {
            return true;
        }
        int v1 = arr_b1.length - 1;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(arr_b1[v2] != arr_b[v2]) {
                return false;
            }
        }
        int v3 = arr_b1[0] & 0xFF;
        return ((byte)(arr_b1[v1] & 0xFF << v3)) == ((byte)(arr_b[v1] & 0xFF << v3));
    }

    @Override  // v
    public v p() {
        return new Vc(this.z, false);  // initializer: Lc;-><init>([BZ)V
    }

    @Override  // v
    public v q() {
        return new qd(this.z, false);  // initializer: Lc;-><init>([BZ)V
    }

    public static c r(byte[] arr_b) {
        if(arr_b.length < 1) {
            throw new IllegalArgumentException("truncated BIT STRING detected");
        }
        int v = arr_b[0] & 0xFF;
        if(v > 0) {
            if(v > 7 || arr_b.length < 2) {
                throw new IllegalArgumentException("invalid pad bits detected");
            }
            int v1 = arr_b[arr_b.length - 1];
            if(v1 != ((byte)(0xFF << v & v1))) {
                return new qd(arr_b, false);  // initializer: Lc;-><init>([BZ)V
            }
        }
        return new Vc(arr_b, false);  // initializer: Lc;-><init>([BZ)V
    }

    public final byte[] s() {
        byte[] arr_b = this.z;
        if(arr_b.length == 1) {
            return s.B;
        }
        int v = arr_b[0] & 0xFF;
        int v1 = arr_b.length - 1;
        if(v1 < 0) {
            throw new IllegalArgumentException(" > " + arr_b.length);
        }
        byte[] arr_b1 = new byte[v1];
        System.arraycopy(arr_b, 1, arr_b1, 0, Math.min(arr_b.length - 1, v1));
        arr_b1[arr_b.length - 2] = (byte)(arr_b1[arr_b.length - 2] & ((byte)(0xFF << v)));
        return arr_b1;
    }

    public static c t(g g0) {
        if(g0 != null && !(g0 instanceof c)) {
            v v0 = g0.d();
            if(!(v0 instanceof c)) {
                throw new IllegalArgumentException("illegal object in getInstance: " + g0.getClass().getName());
            }
            return (c)v0;
        }
        return (c)g0;
    }

    @Override
    public final String toString() {
        return this.e();
    }
}

