public final class L1 extends bn implements dj {
    public final int A;
    public final dj B;
    public final Ca C;

    public L1(dj dj0, Ca ca0, int v) {
        this.A = v;
        this.B = dj0;
        this.C = ca0;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        PJ pJ0 = PJ.a;
        Ca ca0 = this.C;
        dj dj0 = this.B;
        if(this.A != 0) {
            if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                ((cb)object0).Q();
                return pJ0;
            }
            z1.b(CM.j(((cb)object0), -909933713, new L1(dj0, ca0, 0)), ((cb)object0), 438);
            return pJ0;
        }
        if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
            ((cb)object0).Q();
            return pJ0;
        }
        ((cb)object0).V(0x8A9BCE01);
        if(dj0 != null) {
            dj0.k(((cb)object0), 0);
        }
        ((cb)object0).r(false);
        ca0.k(((cb)object0), 0);
        return pJ0;
    }
}

