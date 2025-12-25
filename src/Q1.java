public final class Q1 extends bn implements dj {
    public final int A;
    public final Object B;
    public final dj C;
    public final int D;
    public final Object E;
    public final Object F;

    public Q1(Kj kj0, Zi zi0, Dx dx0, Ca ca0, int v) {
        this.A = 1;
        this.E = kj0;
        this.B = zi0;
        this.F = dx0;
        this.C = ca0;
        this.D = v;
        super(2);
    }

    public Q1(Object object0, Object object1, Object object2, dj dj0, int v, int v1) {
        this.A = v1;
        this.B = object0;
        this.E = object1;
        this.F = object2;
        this.C = dj0;
        this.D = v;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        switch(this.A) {
            case 0: {
                ((Number)object1).intValue();
                R1.c(((Zi)this.B), ((js)this.E), ((De)this.F), ((Ca)this.C), ((cb)object0), (this.D | 1) & -920350135 | ((0x24924924 & (this.D | 1)) >> 1 | 306783378 & (this.D | 1)) | (306783378 & (this.D | 1)) << 1 & (0x24924924 & (this.D | 1)));
                return PJ.a;
            }
            case 1: {
                ((Number)object1).intValue();
                G3.a(((Kj)this.E), ((Zi)this.B), ((Dx)this.F), ((Ca)this.C), ((cb)object0), (this.D | 1) & -920350135 | ((0x24924924 & (this.D | 1)) >> 1 | 306783378 & (this.D | 1)) | (306783378 & (this.D | 1)) << 1 & (0x24924924 & (this.D | 1)));
                return PJ.a;
            }
            case 2: {
                ((Number)object1).intValue();
                cl.f(((yo)this.B), ((js)this.E), ((r1)this.F), this.C, ((cb)object0), (this.D | 1) & -920350135 | ((0x24924924 & (this.D | 1)) >> 1 | 306783378 & (this.D | 1)) | (306783378 & (this.D | 1)) << 1 & (0x24924924 & (this.D | 1)));
                return PJ.a;
            }
            default: {
                ((Number)object1).intValue();
                qJ.h(((Q9)this.B), ((fD)this.E), ((EJ)this.F), ((Ca)this.C), ((cb)object0), (this.D | 1) & -920350135 | ((0x24924924 & (this.D | 1)) >> 1 | 306783378 & (this.D | 1)) | (306783378 & (this.D | 1)) << 1 & (0x24924924 & (this.D | 1)));
                return PJ.a;
            }
        }
    }
}

