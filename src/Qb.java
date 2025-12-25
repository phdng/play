public final class QB extends Qb {
    public SB C;
    public Object D;
    public final SB E;
    public int F;

    public QB(SB sB0, Qb qb0) {
        this.E = sB0;
        super(qb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        this.D = object0;
        this.F |= 0x80000000;
        return this.E.c(0L, this);
    }
}

