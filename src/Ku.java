import androidx.compose.ui.node.a;

public final class Ku extends Su {
    public static final Ku c;

    static {
        Ku.c = new Ku(2, 0, 2);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        int v = oj0.c(0);
        int v1 = oj0.c(1);
        ((a)x40.c).J(v, v1);
    }

    @Override  // Su
    public final String b(int v) {
        if(Lk.u0(v, 0)) {
            return "removeIndex";
        }
        return Lk.u0(v, 1) ? "count" : super.b(v);
    }
}

