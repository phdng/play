import java.util.ArrayList;

public final class Mu extends Su {
    public static final Mu c;

    static {
        Mu.c = new Mu(0, 1, 1);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        Zi zi0 = (Zi)oj0.d(0);
        ((ArrayList)gb0.d).add(zi0);
    }

    // Deobfuscation rating: LOW(20)
    @Override  // Su
    public final String c(int v) {
        return cl.v(v, 0) ? "effect" : super.c(v);
    }
}

