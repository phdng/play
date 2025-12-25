public final class C7 extends bn implements dj {
    public final int A;
    public final long B;
    public final Object C;
    public final Object D;

    public C7(long v, Object object0, Object object1, int v1) {
        this.A = v1;
        this.B = v;
        this.C = object0;
        this.D = object1;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        PJ pJ0 = PJ.a;
        Object object2 = this.D;
        Object object3 = this.C;
        switch(this.A) {
            case 0: {
                if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                yI yI0 = ((EJ)((cb)object0).k(FJ.a)).m;
                Ca ca0 = CM.j(((cb)object0), 0x4F204156, new u1(((Bv)object3), 3, ((Ca)object2)));
                Ik.b(this.B, yI0, ca0, ((cb)object0), 0x180);
                return pJ0;
            }
            case 1: {
                if((3 & ((Number)object1).intValue()) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                ((cb)object0).V(0xAC6AFC22);
                long v = M9.c(R9.d(18, ((cb)object0)), 0.38f);
                w7 w70 = x7.b(((Q9)((cb)object0).k(R9.a))).a(M9.g, this.B, M9.g, v);
                ((cb)object0).r(false);
                ((cb)object0).V(0x855D16F9);
                boolean z = ((cb)object0).f(((KD)object3));
                GD gD0 = ((cb)object0).L();
                if(z || gD0 == Xa.a) {
                    gD0 = new GD(((KD)object3), 1);
                    ((cb)object0).h0(gD0);
                }
                ((cb)object0).r(false);
                CM.g(gD0, null, false, null, w70, null, null, null, null, CM.j(((cb)object0), 0x1F0F8424, new z4(2, ((String)object2))), ((cb)object0), 0x30000000, 494);
                return pJ0;
            }
            default: {
                if((3 & ((Number)object1).intValue()) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return pJ0;
                }
                AH.b(this.B, ((yI)object3), ((dj)object2), ((cb)object0), 0, 0);
                return pJ0;
            }
        }
    }
}

