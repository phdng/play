public final class A5 extends o {
    public g A;
    public r z;

    @Override  // g
    public final v d() {
        h h0 = new h(2);
        h0.a(this.z);
        h0.a(this.A);
        v v0 = new gd(h0);  // initializer: Ly;-><init>(Lh;)V
        v0.B = -1;
        return v0;
    }

    public static A5 i(g g0) {
        if(g0 instanceof A5) {
            return (A5)g0;
        }
        if(g0 == null) {
            throw new IllegalArgumentException("null value in getInstance()");
        }
        y y0 = y.u(g0);
        A5 a50 = new A5();  // initializer: Ljava/lang/Object;-><init>()V
        a50.z = (r)y0.v(0);
        a50.A = y0.v(1);
        return a50;
    }
}

