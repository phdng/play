public final class Ba extends bn implements dj {
    public final int A;
    public final int B;
    public final Ca C;
    public final Object D;
    public final Object E;
    public final Object F;
    public final Object G;
    public final Object H;

    public Ba(int v, dj dj0, Ca ca0, dj dj1, dj dj2, ct ct0, dj dj3) {
        this.A = 1;
        this.B = v;
        this.D = dj0;
        this.C = ca0;
        this.E = dj1;
        this.F = dj2;
        this.G = ct0;
        this.H = dj3;
        super(2);
    }

    public Ba(Ca ca0, Float float0, M9 m90, M9 m91, Float float1, Float float2, int v) {
        this.A = 0;
        this.C = ca0;
        this.D = float0;
        this.G = m90;
        this.H = m91;
        this.E = float1;
        this.F = float2;
        this.B = v;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        if(this.A != 0) {
            if((((Number)object1).intValue() & 3) == 2 && ((cb)object0).D()) {
                ((cb)object0).Q();
                return PJ.a;
            }
            gB.d(this.B, ((dj)this.D), this.C, ((dj)this.E), ((dj)this.F), ((ct)this.G), ((dj)this.H), ((cb)object0), 0);
            return PJ.a;
        }
        ((Number)object1).intValue();
        this.C.a(((Float)this.D), ((M9)this.G), ((M9)this.H), ((Float)this.E), ((Float)this.F), ((cb)object0), this.B & -920350135 | ((0x24924924 & this.B) >> 1 | 306783378 & this.B) | (306783378 & this.B) << 1 & (0x24924924 & this.B) | 1);
        return PJ.a;
    }
}

