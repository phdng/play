public final class N3 extends bn implements bj {
    public final K A;
    public final boolean B;
    public final n3 C;
    public final r6 D;

    public N3(K k0, boolean z, n3 n30, r6 r60) {
        this.A = k0;
        this.B = z;
        this.C = n30;
        this.D = r60;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        ((xn)object0).b();
        if(((Boolean)this.A.c()).booleanValue()) {
            n3 n30 = this.C;
            r6 r60 = this.D;
            if(this.B) {
                long v = ((xn)object0).z.w();
                long v1 = ((xn)object0).z.A.q();
                ((xn)object0).z.A.o().f();
                ((r1)((xn)object0).z.A.A).x(-1.0f, 1.0f, v);
                Mf.p0(((xn)object0), n30, r60);
                ((xn)object0).z.A.o().b();
                ((xn)object0).z.A.u(v1);
                return PJ.a;
            }
            Mf.p0(((xn)object0), n30, r60);
        }
        return PJ.a;
    }
}

