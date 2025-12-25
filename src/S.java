import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public abstract class s extends v implements t {
    public static final b A;
    public static final byte[] B;
    public final byte[] z;

    static {
        s.A = new b(s.class, 14);
        s.B = new byte[0];
    }

    public s(byte[] arr_b) {
        if(arr_b == null) {
            throw new NullPointerException("\'string\' cannot be null");
        }
        this.z = arr_b;
    }

    @Override  // Vk
    public final v a() {
        return this;
    }

    @Override  // t
    public final InputStream c() {
        return new ByteArrayInputStream(this.z);
    }

    @Override  // v
    public final int hashCode() {
        return Wl.E(this.z);
    }

    @Override  // v
    public final boolean i(v v0) {
        return v0 instanceof s ? Arrays.equals(this.z, ((s)v0).z) : false;
    }

    @Override  // v
    public v p() {
        return new dd(this.z);  // initializer: Ls;-><init>([B)V
    }

    @Override  // v
    public v q() {
        return new dd(this.z);  // initializer: Ls;-><init>([B)V
    }

    public static s r(Object object0) {
        if(object0 != null && !(object0 instanceof s)) {
            if(object0 instanceof g) {
                v v0 = ((g)object0).d();
                if(v0 instanceof s) {
                    return (s)v0;
                }
            }
            else if(object0 instanceof byte[]) {
                try {
                    return (s)s.A.h(((byte[])object0));
                }
                catch(IOException iOException0) {
                    throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + iOException0.getMessage());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + object0.getClass().getName());
        }
        return (s)object0;
    }

    @Override
    public final String toString() {
        return "#" + tF.a(Xj.c(this.z, this.z.length));
    }
}

