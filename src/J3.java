public final class J3 extends bn implements dj {
    public final js A;
    public final boolean B;
    public final QH C;
    public final boolean D;

    public J3(js js0, boolean z, QH qH0, boolean z1) {
        this.A = js0;
        this.B = z;
        this.C = qH0;
        this.D = z1;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
            ((cb)object0).Q();
            return PJ.a;
        }
        I3 i30 = new I3(this.C, this.D, this.B);
        Lm.f(uC.a(this.A, false, i30), new K(4, this.C), this.B, ((cb)object0), 0);
        return PJ.a;
    }
}

