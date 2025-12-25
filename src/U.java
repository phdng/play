public final class U extends bn implements bj {
    public final int A;
    public final Ff B;

    public U(Ff ff0, int v) {
        this.A = v;
        this.B = ff0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        if(this.A != 0) {
            long v = Ik.N(((tx)object0), true);
            return this.B.f0.a(v) == 0.0f ? Boolean.valueOf(((boolean)0)) : Boolean.valueOf(((boolean)1));
        }
        return (Boolean)this.B.O.n(((tx)object0));
    }
}

