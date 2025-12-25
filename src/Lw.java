import java.util.Iterator;

public final class Lw extends v0 implements Mw {
    public final Object A;
    public final yw B;
    public static final Lw C;
    public final Object z;

    static {
        Lw.C = new Lw(B1.R, B1.R, yw.B);
    }

    public Lw(Object object0, Object object1, yw yw0) {
        this.z = object0;
        this.A = object1;
        this.B = yw0;
    }

    @Override  // N
    public final int a() {
        this.B.getClass();
        return this.B.A;
    }

    @Override  // N
    public final boolean contains(Object object0) {
        return this.B.containsKey(object0);
    }

    @Override
    public final Iterator iterator() {
        return new sj(this.z, this.B);
    }
}

