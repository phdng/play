public final class Go extends Qb {
    public Ko C;
    public dt D;
    public dj E;
    public Object F;
    public final Ko G;
    public int H;

    public Go(Ko ko0, Qb qb0) {
        this.G = ko0;
        super(qb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        this.F = object0;
        this.H |= 0x80000000;
        return this.G.e(null, null, this);
    }
}

