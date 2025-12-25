public final class Ax extends bn implements Zi {
    public final Zy A;
    public final Bx B;
    public final Ml C;
    public final long D;

    public Ax(Zy zy0, Bx bx0, Ml ml0, long v, long v1) {
        this.A = zy0;
        this.B = bx0;
        this.C = ml0;
        this.D = v1;
        super(0);
    }

    @Override  // Zi
    public final Object c() {
        int v3;
        Kj kj0 = this.B.L;
        long v = kj0.b.a();
        if(!pl.H(v)) {
            v = kj0.c;
        }
        kj0.c = v;
        int v1 = kj0.a.ordinal();
        if(v1 == 0) {
            v3 = 0;
        }
        else {
            long v2 = this.D;
            switch(v1) {
                case 1: {
                    v3 = (int)(v2 >> 0x20);
                    break;
                }
                case 2: {
                    v3 = ((int)(v2 >> 0x20)) / 2;
                    break;
                }
                default: {
                    throw new oa();  // initializer: Ljava/lang/RuntimeException;-><init>()V
                }
            }
        }
        long v4 = ol.b(Pr.z(Wt.d(v)), Pr.z(Wt.e(v)));
        this.A.z = ((long)(this.C.b + ((int)(v4 & 0xFFFFFFFFL)))) & 0xFFFFFFFFL | ((long)(this.C.a + ((int)(v4 >> 0x20)) - v3)) << 0x20;
        return PJ.a;
    }
}

