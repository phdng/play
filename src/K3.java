public final class K3 extends bn implements dj {
    public final int A;
    public final boolean B;
    public final boolean C;
    public final Object D;
    public final Object E;
    public final Object F;

    public K3(QK qK0, js js0, boolean z, QH qH0, boolean z1) {
        this.A = 0;
        this.D = qK0;
        this.E = js0;
        this.B = z;
        this.F = qH0;
        this.C = z1;
        super(2);
    }

    public K3(boolean z, boolean z1, Ns ns0, nH nH0, cD cD0) {
        this.A = 1;
        this.B = z;
        this.C = z1;
        this.D = ns0;
        this.E = nH0;
        this.F = cD0;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        if(this.A != 0) {
            if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                ((cb)object0).Q();
                return PJ.a;
            }
            ev.a.a(this.B, this.C, ((Ns)this.D), ((nH)this.E), ((cD)this.F), 0.0f, 0.0f, ((cb)object0), 0xC00000, 0x60);
            return PJ.a;
        }
        if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
            ((cb)object0).Q();
            return PJ.a;
        }
        qJ.c(mb.p.a(((QK)this.D)), CM.j(((cb)object0), 0xB032A260, new J3(((js)this.E), this.B, ((QH)this.F), this.C)), ((cb)object0), 56);
        return PJ.a;
    }
}

