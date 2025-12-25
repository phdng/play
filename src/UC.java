import java.util.Arrays;

public final class Uc extends v implements B {
    public static final b A;
    public final char[] z;

    static {
        Uc.A = new b(Uc.class, 0);
    }

    public Uc(byte[] arr_b) {
        if(arr_b == null) {
            throw new NullPointerException("\'string\' cannot be null");
        }
        if((arr_b.length & 1) != 0) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        int v = arr_b.length / 2;
        char[] arr_c = new char[v];
        for(int v1 = 0; v1 != v; ++v1) {
            arr_c[v1] = (char)(arr_b[v1 * 2 + 1] & 0xFF | arr_b[v1 * 2] << 8);
        }
        this.z = arr_c;
    }

    public Uc(char[] arr_c) {
        this.z = arr_c;
    }

    @Override  // B
    public final String e() {
        return new String(this.z);
    }

    @Override  // v
    public final int hashCode() {
        char[] arr_c = this.z;
        if(arr_c == null) {
            return 0;
        }
        int v = arr_c.length;
        int v1;
        for(v1 = v + 1; true; v1 = v1 * 0x101 ^ arr_c[v]) {
            --v;
            if(v < 0) {
                break;
            }
        }
        return v1;
    }

    @Override  // v
    public final boolean i(v v0) {
        return v0 instanceof Uc ? Arrays.equals(this.z, ((Uc)v0).z) : false;
    }

    @Override  // v
    public final void j(r1 r10, boolean z) {
        char[] arr_c = this.z;
        r10.G(30, z);
        r10.B(arr_c.length * 2);
        byte[] arr_b = new byte[8];
        int v = arr_c.length & -4;
        int v1 = 0;
        while(v1 < v) {
            int v2 = arr_c[v1];
            int v3 = arr_c[v1 + 1];
            int v4 = arr_c[v1 + 2];
            int v5 = arr_c[v1 + 3];
            v1 += 4;
            arr_b[0] = (byte)(v2 >> 8);
            arr_b[1] = (byte)v2;
            arr_b[2] = (byte)(v3 >> 8);
            arr_b[3] = (byte)v3;
            arr_b[4] = (byte)(v4 >> 8);
            arr_b[5] = (byte)v4;
            arr_b[6] = (byte)(v5 >> 8);
            arr_b[7] = (byte)v5;
            r10.A(arr_b, 0, 8);
        }
        if(v1 < arr_c.length) {
            int v6 = 0;
            do {
                int v7 = arr_c[v1];
                ++v1;
                int v8 = v6 + 1;
                arr_b[v6] = (byte)(v7 >> 8);
                v6 += 2;
                arr_b[v8] = (byte)v7;
            }
            while(v1 < arr_c.length);
            r10.A(arr_b, 0, v6);
        }
    }

    @Override  // v
    public final boolean k() {
        return false;
    }

    @Override  // v
    public final int m(boolean z) {
        return r1.q(this.z.length * 2, z);
    }

    @Override
    public final String toString() {
        return this.e();
    }
}

