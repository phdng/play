public final class A1 extends o {
    public g A;
    public r z;

    public A1(r r0) {
        this.z = r0;
    }

    public A1(r r0, g g0) {
        this.z = r0;
        this.A = g0;
    }

    @Override  // g
    public final v d() {
        h h0 = new h(2);
        h0.a(this.z);
        g g0 = this.A;
        if(g0 != null) {
            h0.a(g0);
        }
        v v0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        v0.B = -1;
        return v0;
    }

    public static A1 i(Object object0) {
        if(object0 instanceof A1) {
            return (A1)object0;
        }
        if(object0 != null) {
            y y0 = y.u(object0);
            A1 a10 = new A1();  // initializer: Ljava/lang/Object;-><init>()V
            if(y0.size() < 1 || y0.size() > 2) {
                throw new IllegalArgumentException("Bad sequence size: " + y0.size());
            }
            a10.z = r.u(y0.v(0));
            if(y0.size() == 2) {
                a10.A = y0.v(1);
                return a10;
            }
            a10.A = null;
            return a10;
        }
        return null;
    }
}

