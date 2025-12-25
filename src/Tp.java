public final class Tp extends bn implements Zi {
    public final int A;
    public final mH B;

    public Tp(mH mH0, int v) {
        this.A = v;
        this.B = mH0;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        if(this.A != 0) {
            this.B.d();
            return PJ.a;
        }
        this.B.a();
        return PJ.a;
    }
}

