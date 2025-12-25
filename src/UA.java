public final class Ua extends bn implements dj {
    public final int A;
    public final int B;
    public final Object C;

    public Ua(int v, int v1, Object object0) {
        this.A = v1;
        this.C = object0;
        this.B = v;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        switch(this.A) {
            case 0: {
                ((Number)object1).intValue();
                ((Va)this.C).a((this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)), ((cb)object0));
                return PJ.a;
            }
            case 1: {
                ((Number)object1).intValue();
                Wl.f(((PH)this.C), ((cb)object0), (this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)));
                return PJ.a;
            }
            case 2: {
                ((Number)object1).intValue();
                ((Ce)this.C).a((this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)), ((cb)object0));
                return PJ.a;
            }
            case 3: {
                ((Number)object1).intValue();
                ((nl)this.C).a((this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)), ((cb)object0));
                return PJ.a;
            }
            case 4: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return PJ.a;
                }
                Tl tl0 = ((xo)this.C).b.a.f(this.B);
                ((Ca)tl0.c.B).h(((xo)this.C).c, ((int)(this.B - tl0.a)), ((cb)object0), 0);
                return PJ.a;
            }
            default: {
                ((Number)object1).intValue();
                ((Bx)this.C).a((this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)), ((cb)object0));
                return PJ.a;
            }
        }
    }
}

