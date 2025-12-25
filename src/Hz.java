public final class Hz implements df {
    public final int a;
    public final Lz b;

    public Hz(Lz lz0, int v) {
        this.a = v;
        this.b = lz0;
        super();
    }

    @Override  // df
    public final double a(double f) {
        if(this.a != 0) {
            double f1 = Lk.k0(f, this.b.e, this.b.f);
            return this.b.n.a(f1);
        }
        return Lk.k0(this.b.k.a(f), this.b.e, this.b.f);
    }
}

