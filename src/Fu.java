public final class Fu extends Su {
    public static final Fu c;

    static {
        Fu.c = new Fu(0, 3, 1);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        BD bD0 = (BD)oj0.d(1);
        J1 j10 = (J1)oj0.d(0);
        Jh jh0 = (Jh)oj0.d(2);
        ED eD1 = bD0.e();
        try {
            if(jh0.b.d()) {
                jh0.a.c(x40, eD1, gb0);
                eD0.d();
                j10.getClass();
                eD0.s(bD0, bD0.a(j10));
                eD0.j();
                return;
            }
            qJ.x("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        finally {
            eD1.e();
        }
        throw null;
    }

    @Override  // Su
    public final String c(int v) {
        if(cl.v(v, 0)) {
            return "anchor";
        }
        if(cl.v(v, 1)) {
            return "from";
        }
        return cl.v(v, 2) ? "fixups" : super.c(v);
    }
}

