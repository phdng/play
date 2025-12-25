public final class Tg extends bn implements bj {
    public final int A;
    public final bj B;

    public Tg(int v, bj bj0) {
        this.A = v;
        this.B = bj0;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        int v;
        switch(this.A) {
            case 0: {
                int v1 = ((Number)this.B.n(((int)(((Pl)object0).a & 0xFFFFFFFFL)))).intValue();
                return new Pl(pl.a(((int)(((Pl)object0).a >> 0x20)), v1));
            }
            case 1: {
                int v2 = ((Number)this.B.n(((int)(((Pl)object0).a & 0xFFFFFFFFL)))).intValue();
                return new Pl(pl.a(((int)(((Pl)object0).a >> 0x20)), v2));
            }
            default: {
                synchronized(gE.b) {
                    v = gE.d;
                    gE.d = v + 1;
                }
                return new Fy(v, ((eE)object0), this.B);
            }
        }
    }
}

