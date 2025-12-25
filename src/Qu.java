public final class Qu extends Su {
    public static final Qu c;

    static {
        Qu.c = new Qu(1, 0, 2);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        int v1 = oj0.c(0);
        for(int v = 0; v < v1; ++v) {
            x40.s();
        }
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Su
    public final String b(int v) {
        return Lk.u0(v, 0) ? "count" : super.b(v);
    }
}

