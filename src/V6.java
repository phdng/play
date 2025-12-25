public final class V6 extends Qb {
    public Vy C;
    public Object[] D;
    public int E;
    public int F;
    public Object G;
    public final W6 H;
    public int I;

    public V6(W6 w60, Qb qb0) {
        this.H = w60;
        super(qb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        this.G = object0;
        this.I |= 0x80000000;
        return this.H.a(null, this);
    }
}

