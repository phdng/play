import java.util.ArrayList;

public final class Iu extends Su {
    public static final Iu c;

    static {
        Iu.c = new Iu(0, 1, 1);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        dz dz0 = (dz)oj0.d(0);
        ((ArrayList)gb0.b).add(dz0);
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Su
    public final String c(int v) {
        return cl.v(v, 0) ? "value" : super.c(v);
    }
}

