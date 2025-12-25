public final class Kz extends bn implements bj {
    public final int A;
    public final Lz B;

    public Kz(Lz lz0, int v) {
        this.A = v;
        this.B = lz0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.A != 0) {
            return Lk.k0(this.B.k.a(((Number)object0).doubleValue()), this.B.e, this.B.f);
        }
        double f = Lk.k0(((Number)object0).doubleValue(), this.B.e, this.B.f);
        return this.B.n.a(f);
    }
}

