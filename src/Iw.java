import java.util.Iterator;

public final class Iw extends N {
    public final yw z;

    public Iw(yw yw0) {
        this.z = yw0;
    }

    @Override  // N
    public final int a() {
        this.z.getClass();
        return this.z.A;
    }

    @Override  // N
    public final boolean contains(Object object0) {
        return this.z.containsValue(object0);
    }

    @Override
    public final Iterator iterator() {
        yw yw0 = this.z;
        kJ[] arr_kJ = new kJ[8];
        for(int v = 0; v < 8; ++v) {
            arr_kJ[v] = new lJ(2);
        }
        return new Hw(yw0.z, arr_kJ);  // initializer: Lzw;-><init>(LjJ;[LkJ;)V
    }
}

