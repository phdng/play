import androidx.compose.ui.node.a;

public final class Hu extends Su {
    public static final Hu c;

    static {
        Hu.c = new Hu(3, 0, 2);  // initializer: LSu;-><init>(III)V
    }

    @Override  // Su
    public final void a(oj oj0, X4 x40, ED eD0, gb gb0) {
        int v = oj0.c(0);
        int v1 = oj0.c(1);
        int v2 = oj0.c(2);
        ((a)x40.c).F(v, v1, v2);
    }

    @Override  // Su
    public final String b(int v) {
        if(Lk.u0(v, 0)) {
            return "from";
        }
        if(Lk.u0(v, 1)) {
            return "to";
        }
        return Lk.u0(v, 2) ? "count" : super.b(v);
    }
}

