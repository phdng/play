import java.util.List;

public final class Tk extends h0 {
    public final int A;
    public final int B;
    public final m0 z;

    public Tk(m0 m00, int v, int v1) {
        this.z = m00;
        this.A = v;
        Lk.g0(v, v1, m00.a());
        this.B = v1 - v;
    }

    @Override  // N
    public final int a() {
        return this.B;
    }

    @Override
    public final Object get(int v) {
        Lk.e0(v, this.B);
        return this.z.get(this.A + v);
    }

    @Override  // h0
    public final List subList(int v, int v1) {
        Lk.g0(v, v1, this.B);
        return new Tk(this.z, v + this.A, this.A + v1);
    }
}

