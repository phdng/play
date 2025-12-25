public final class P5 extends s {
    public final int C;
    public final s[] D;

    public P5(byte[] arr_b, s[] arr_s) {
        super(arr_b);
        this.D = arr_s;
        this.C = 1000;
    }

    @Override  // v
    public final void j(r1 r10, boolean z) {
        if(!this.k()) {
            r10.G(4, z);
            r10.B(this.z.length);
            r10.A(this.z, 0, this.z.length);
            return;
        }
        r10.G(36, z);
        r10.z(0x80);
        s[] arr_s = this.D;
        if(arr_s == null) {
            for(int v = 0; true; v += v1) {
                byte[] arr_b = this.z;
                if(v >= arr_b.length) {
                    break;
                }
                int v1 = Math.min(arr_b.length - v, this.C);
                r10.G(4, true);
                r10.B(v1);
                r10.A(this.z, v, v1);
            }
        }
        else {
            r10.I(arr_s);
        }
        r10.z(0);
        r10.z(0);
    }

    @Override  // v
    public final boolean k() {
        return this.D != null || this.z.length > this.C;
    }

    @Override  // v
    public final int m(boolean z) {
        byte[] arr_b = this.z;
        if(!this.k()) {
            return r1.q(arr_b.length, z);
        }
        int v = z ? 4 : 3;
        s[] arr_s = this.D;
        if(arr_s != null) {
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                v += arr_s[v1].m(true);
            }
            return v;
        }
        int v2 = arr_b.length / this.C;
        v += r1.q(this.C, true) * v2;
        int v3 = arr_b.length - v2 * this.C;
        return v3 <= 0 ? v : v + r1.q(v3, true);
    }

    public static byte[] s(s[] arr_s) {
        switch(arr_s.length) {
            case 0: {
                return s.B;
            }
            case 1: {
                return arr_s[0].z;
            }
            default: {
                int v1 = 0;
                for(int v = 0; v < arr_s.length; ++v) {
                    v1 += arr_s[v].z.length;
                }
                byte[] arr_b = new byte[v1];
                int v3 = 0;
                for(int v2 = 0; v2 < arr_s.length; ++v2) {
                    byte[] arr_b1 = arr_s[v2].z;
                    System.arraycopy(arr_b1, 0, arr_b, v3, arr_b1.length);
                    v3 += arr_b1.length;
                }
                return arr_b;
            }
        }
    }
}

