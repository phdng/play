public final class M5 extends c {
    public final int C;
    public final c[] D;

    public M5(byte[] arr_b, int v) {
        super(arr_b, v);
        this.D = null;
        this.C = 1000;
    }

    public M5(c[] arr_c) {
        super(M5.u(arr_c), false);
        this.D = arr_c;
        this.C = 1000;
    }

    @Override  // v
    public final void j(r1 r10, boolean z) {
        byte[] arr_b = this.z;
        if(!this.k()) {
            r10.G(3, z);
            r10.B(arr_b.length);
            r10.A(arr_b, 0, arr_b.length);
            return;
        }
        r10.G(35, z);
        r10.z(0x80);
        c[] arr_c = this.D;
        if(arr_c != null) {
            r10.I(arr_c);
        }
        else if(arr_b.length >= 2) {
            int v = arr_b[0];
            int v1 = arr_b.length - 1;
            int v2 = this.C;
            while(v1 > v2 - 1) {
                r10.G(3, true);
                r10.B(v2);
                r10.z(0);
                r10.A(arr_b, arr_b.length - v1, v2 - 1);
                v1 -= v2 - 1;
            }
            r10.G(3, true);
            r10.B(v1 + 1);
            r10.z(v);
            r10.A(arr_b, arr_b.length - v1, v1);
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
        c[] arr_c = this.D;
        if(arr_c != null) {
            for(int v1 = 0; v1 < arr_c.length; ++v1) {
                v += arr_c[v1].m(true);
            }
            return v;
        }
        if(arr_b.length >= 2) {
            int v2 = (arr_b.length - 2) / (this.C - 1);
            return r1.q(arr_b.length - (this.C - 1) * v2, true) + (r1.q(this.C, true) * v2 + v);
        }
        return v;
    }

    public static byte[] u(c[] arr_c) {
        switch(arr_c.length) {
            case 0: {
                return new byte[]{0};
            }
            case 1: {
                return arr_c[0].z;
            }
            default: {
                int v1 = arr_c.length - 1;
                int v3 = 0;
                for(int v2 = 0; v2 < v1; ++v2) {
                    byte[] arr_b = arr_c[v2].z;
                    if(arr_b[0] != 0) {
                        throw new IllegalArgumentException("only the last nested bitstring can have padding");
                    }
                    v3 += arr_b.length - 1;
                }
                byte[] arr_b1 = arr_c[v1].z;
                byte b = arr_b1[0];
                byte[] arr_b2 = new byte[v3 + arr_b1.length];
                arr_b2[0] = b;
                int v4 = 1;
                for(int v = 0; v < arr_c.length; ++v) {
                    byte[] arr_b3 = arr_c[v].z;
                    System.arraycopy(arr_b3, 1, arr_b2, v4, arr_b3.length - 1);
                    v4 += arr_b3.length - 1;
                }
                return arr_b2;
            }
        }
    }
}

