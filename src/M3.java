public final class M3 extends bn implements dj {
    public final int A;
    public final boolean B;
    public final int C;
    public final Object D;
    public final Object E;

    public M3(js js0, K k0, boolean z, int v) {
        this.A = 0;
        this.D = js0;
        this.E = k0;
        this.B = z;
        this.C = v;
        super(2);
    }

    public M3(boolean z, Az az0, PH pH0, int v) {
        this.A = 1;
        this.B = z;
        this.D = az0;
        this.E = pH0;
        this.C = v;
        super(2);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        ((Number)object1).intValue();
        if(this.A != 0) {
            pl.g(this.B, ((Az)this.D), ((PH)this.E), ((cb)object0), (this.C | 1) & -920350135 | ((0x24924924 & (this.C | 1)) >> 1 | 306783378 & (this.C | 1)) | (306783378 & (this.C | 1)) << 1 & (0x24924924 & (this.C | 1)));
            return PJ.a;
        }
        Lm.f(((js)this.D), ((K)this.E), this.B, ((cb)object0), (this.C | 1) & -920350135 | ((0x24924924 & (this.C | 1)) >> 1 | 306783378 & (this.C | 1)) | (306783378 & (this.C | 1)) << 1 & (0x24924924 & (this.C | 1)));
        return PJ.a;
    }
}

