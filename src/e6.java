public final class E6 extends bn implements bj {
    public final int A;
    public final long B;
    public final long C;
    public final Object D;
    public final Object E;

    public E6(Object object0, long v, long v1, Object object1, int v2) {
        this.A = v2;
        this.D = object0;
        this.B = v;
        this.C = v1;
        this.E = object1;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        PJ pJ0 = PJ.a;
        Object object1 = this.D;
        Object object2 = this.E;
        if(this.A != 0) {
            ((Zp)object0).getClass();
            Zp.h(((Sw)object1), ((int)(this.B >> 0x20)) + ((int)(this.C >> 0x20)), ((int)(this.B & 0xFFFFFFFFL)) + ((int)(this.C & 0xFFFFFFFFL)), 0.0f, ((d4)object2));
            return pJ0;
        }
        ((xn)object0).b();
        Mf.r(((xn)object0), ((GE)object1), this.B, this.C, 0.0f, ((Nf)object2), 104);
        return pJ0;
    }
}

