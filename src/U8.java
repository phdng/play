public final class U8 extends bn implements dj {
    public final boolean A;
    public final bj B;
    public final js C;
    public final boolean D;
    public final S8 E;
    public final Ns F;
    public final int G;

    public U8(boolean z, bj bj0, js js0, boolean z1, S8 s80, Ns ns0, int v) {
        this.A = z;
        this.B = bj0;
        this.C = js0;
        this.D = z1;
        this.E = s80;
        this.F = ns0;
        this.G = v;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((Number)object1).intValue();
        W8.a(this.A, this.B, this.C, this.D, this.E, this.F, ((cb)object0), (this.G | 1) & -920350135 | ((0x24924924 & (this.G | 1)) >> 1 | 306783378 & (this.G | 1)) | (306783378 & (this.G | 1)) << 1 & (0x24924924 & (this.G | 1)));
        return PJ.a;
    }
}

