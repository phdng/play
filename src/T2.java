public final class T2 extends bn implements bj {
    public final int A;
    public final float B;
    public final Object C;
    public final Object D;

    public T2(float f, n3 n30, r6 r60) {
        this.A = 0;
        this.B = f;
        this.C = n30;
        this.D = r60;
        super(1);
    }

    public T2(Object object0, float f, Object object1, int v) {
        this.A = v;
        this.C = object0;
        this.B = f;
        this.D = object1;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        long v1;
        switch(this.A) {
            case 0: {
                ((xn)object0).b();
                long v2 = ((xn)object0).z.A.q();
                ((xn)object0).z.A.o().f();
                G7 g70 = (G7)((r1)((xn)object0).z.A.A).A;
                g70.o().p(this.B, 0.0f);
                W7 w70 = g70.o();
                w70.p(Wt.d(Wt.b), Wt.e(Wt.b));
                w70.t();
                w70.p(-Wt.d(Wt.b), -Wt.e(Wt.b));
                Mf.p0(((xn)object0), ((n3)this.C), ((r6)this.D));
                ((xn)object0).z.A.o().b();
                ((xn)object0).z.A.u(v2);
                return PJ.a;
            }
            case 1: {
                Re re0 = (Re)object0;
                p4 p40 = (p4)this.C;
                float f5 = ((Number)p40.e.getValue()).floatValue();
                float f6 = this.B;
                if(f5 != f6) {
                    hG hG0 = new hG(p40, f6, null);
                    qJ.O(((Ob)this.D), null, 0, hG0, 3);
                }
                return new B3(2);
            }
            default: {
                long v = ((Number)object0).longValue();
                YJ yJ0 = (YJ)this.C;
                if(yJ0.b == 0x8000000000000000L) {
                    yJ0.b = v;
                }
                float f = yJ0.e;
                I4 i40 = new I4(f);
                float f1 = this.B;
                I4 i41 = YJ.f;
                if(Float.compare(f1, 0.0f) == 0) {
                    I4 i42 = new I4(f);
                    v1 = yJ0.a.b(i42, i41, yJ0.c);
                }
                else {
                    double f2 = (double)(((float)(v - yJ0.b)) / f1);
                    if(Double.isNaN(f2)) {
                        throw new IllegalArgumentException("Cannot round NaN value.");
                    }
                    v1 = Math.round(f2);
                }
                float f3 = ((I4)yJ0.a.e(v1, i40, i41, yJ0.c)).a;
                yJ0.c = (I4)yJ0.a.c(v1, i40, i41, yJ0.c);
                yJ0.b = v;
                float f4 = yJ0.e - f3;
                yJ0.e = f3;
                ((bj)this.D).n(f4);
                return PJ.a;
            }
        }
    }
}

