public final class Bu extends Su {
    public static final Bu c;

    static {
        Bu.c = new Bu(0, 1, 1);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        J1 j10 = (J1)oj0.d(0);
        j10.getClass();
        eD0.k(eD0.c(j10));
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Su
    public final String c(int v) {
        return cl.v(v, 0) ? "anchor" : super.c(v);
    }
}

