public final class Lu extends Su {
    public static final Lu c;

    static {
        Lu.c = new Lu(0, 0, 3);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        if(eD0.m == 0) {
            eD0.x();
            eD0.r = 0;
            eD0.s = eD0.m() - eD0.g;
            eD0.h = 0;
            eD0.i = 0;
            eD0.n = 0;
            return;
        }
        qJ.x("Cannot reset when inserting");
        throw null;
    }
}

