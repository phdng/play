public final class Pu extends Su {
    public static final Pu c;

    static {
        Pu.c = new Pu(0, 2, 1);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        ((dj)oj0.d(1)).k(x40.j(), oj0.d(0));
    }

    @Override  // Su
    public final String c(int v) {
        if(cl.v(v, 0)) {
            return "value";
        }
        return cl.v(v, 1) ? "block" : super.c(v);
    }
}

