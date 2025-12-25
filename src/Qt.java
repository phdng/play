public final class Qt extends o {
    public r A;
    public A1 B;
    public Vc C;
    public i z;

    @Override  // g
    public final v d() {
        h h0 = new h(4);
        h0.a(this.z);
        r r0 = this.A;
        if(r0 != null) {
            h0.a(r0);
        }
        h0.a(this.B);
        h0.a(this.C);
        v v0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        v0.B = -1;
        return v0;
    }

    public static Qt i(C c0) {
        i i0;
        int v = 0;
        y y0 = (y)y.A.k(c0, false);
        if(y0 != null) {
            y y1 = y.u(y0);
            Qt qt0 = new Qt();  // initializer: Ljava/lang/Object;-><init>()V
            if(y1.size() > 4 || y1.size() < 3) {
                throw new IllegalArgumentException("Bad sequence size: " + y1.size());
            }
            g g0 = y1.v(0);
            if(g0 == null || g0 instanceof i) {
                i0 = (i)g0;
            }
            else {
                if(!(g0 instanceof byte[])) {
                    throw new IllegalArgumentException("illegal object in getInstance: " + g0.getClass().getName());
                }
                try {
                    v v1 = v.o(((byte[])g0));
                    if(!i.class.isInstance(v1)) {
                        throw new IllegalStateException("unexpected object: " + v1.getClass().getName());
                    }
                    i0 = (i)v1;
                    goto label_18;
                }
                catch(Exception exception0) {
                }
                throw new IllegalArgumentException("encoding error in getInstance: " + exception0.toString());
            }
        label_18:
            qt0.z = i0;
            if(y1.size() == 4) {
                v = 1;
                qt0.A = r.u(y1.v(1));
            }
            qt0.B = A1.i(y1.v(v + 1));
            qt0.C = Vc.v(y1.v(v + 2));
            return qt0;
        }
        return null;
    }
}

