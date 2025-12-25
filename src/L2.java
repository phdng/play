import java.util.Arrays;

public final class L2 extends bn implements dj {
    public final int A;
    public final int B;
    public final Object C;
    public final Object D;

    public L2(int v, xo xo0, Object object0) {
        this.A = 5;
        this.C = xo0;
        this.B = v;
        this.D = object0;
        super(2);
    }

    public L2(Ca ca0, Object object0, int v) {
        this.A = 2;
        this.D = ca0;
        this.C = object0;
        this.B = v;
        super(2);
    }

    public L2(Object object0, hj hj0, int v, int v1) {
        this.A = v1;
        this.C = object0;
        this.D = hj0;
        this.B = v;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        switch(this.A) {
            case 0: {
                ((Number)object1).intValue();
                P2.a(((n2)this.C), ((Ca)this.D), ((cb)object0), (this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)));
                return PJ.a;
            }
            case 1: {
                ((Number)object1).intValue();
                Lm.a(((js)this.C), ((bj)this.D), ((cb)object0), (this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)));
                return PJ.a;
            }
            case 2: {
                ((Number)object1).intValue();
                ((Ca)this.D).b(this.C, ((cb)object0), this.B & -920350135 | ((0x24924924 & this.B) >> 1 | 306783378 & this.B) | (306783378 & this.B) << 1 & (0x24924924 & this.B) | 1);
                return PJ.a;
            }
            case 3: {
                ((Number)object1).intValue();
                qJ.d(((yy[])Arrays.copyOf(((yy[])this.C), ((yy[])this.C).length)), ((dj)this.D), ((cb)object0), (this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)));
                return PJ.a;
            }
            case 4: {
                ((Number)object1).intValue();
                qJ.c(((yy)this.C), ((dj)this.D), ((cb)object0), (this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)));
                return PJ.a;
            }
            case 5: {
                if((((Number)object1).intValue() & 11) == 2 && ((cb)object0).D()) {
                    ((cb)object0).Q();
                    return PJ.a;
                }
                ((xo)this.C).a(this.B, this.D, ((cb)object0), 0x40);
                return PJ.a;
            }
            case 6: {
                ((Number)object1).intValue();
                Lm.g(((js)this.C), ((dj)this.D), ((cb)object0), (this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)));
                return PJ.a;
            }
            default: {
                ((Number)object1).intValue();
                kI.a(((yI)this.C), ((Ca)this.D), ((cb)object0), (this.B | 1) & -920350135 | ((0x24924924 & (this.B | 1)) >> 1 | 306783378 & (this.B | 1)) | (306783378 & (this.B | 1)) << 1 & (0x24924924 & (this.B | 1)));
                return PJ.a;
            }
        }
    }
}

