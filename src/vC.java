public class Vc extends c {
    @Override  // v
    public final void j(r1 r10, boolean z) {
        byte[] arr_b = this.z;
        int v = arr_b[0] & 0xFF;
        int v1 = arr_b.length - 1;
        int v2 = arr_b[v1];
        int v3 = (byte)(0xFF << v & v2);
        if(v2 == v3) {
            r10.D(3, z, arr_b);
            return;
        }
        r10.G(3, z);
        r10.B(arr_b.length);
        r10.A(arr_b, 0, v1);
        r10.z(v3);
    }

    @Override  // v
    public final boolean k() {
        return false;
    }

    @Override  // v
    public final int m(boolean z) {
        return r1.q(this.z.length, z);
    }

    @Override  // c
    public final v p() {
        return this;
    }

    @Override  // c
    public final v q() {
        return this;
    }

    public static Vc u(C c0) {
        v v0 = c0.u();
        return v0 instanceof Vc ? Vc.v(v0) : new Vc(s.r(v0).z, true);  // initializer: Lc;-><init>([BZ)V
    }

    public static Vc v(Object object0) {
        if(object0 != null && !(object0 instanceof Vc)) {
            if(object0 instanceof c) {
                return (Vc)((c)object0).p();
            }
            if(object0 instanceof byte[]) {
                try {
                    return (Vc)((c)v.o(((byte[])object0))).p();
                }
                catch(Exception exception0) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + exception0.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + object0.getClass().getName());
        }
        return (Vc)object0;
    }
}

