public final class Eu extends Su {
    public static final Eu c;

    static {
        Eu.c = new Eu(0, 2, 1);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        BD bD0 = (BD)oj0.d(1);
        J1 j10 = (J1)oj0.d(0);
        eD0.d();
        j10.getClass();
        eD0.s(bD0, bD0.a(j10));
        eD0.j();
    }

    @Override  // Su
    public final String c(int v) {
        if(cl.v(v, 0)) {
            return "anchor";
        }
        return cl.v(v, 1) ? "from" : super.c(v);
    }
}

