public final class G5 extends Qb {
    public vA C;
    public Object D;
    public final H5 E;
    public int F;

    public G5(H5 h50, Qb qb0) {
        this.E = h50;
        super(qb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        this.D = object0;
        this.F |= 0x80000000;
        return this.E.f(this);
    }
}

