public final class A3 extends bn implements bj {
    public final int A;
    public final Object B;
    public final Object C;
    public final Object D;
    public final Object E;

    public A3(Bx bx0, Zi zi0, Dx dx0, String s, jn jn0) {
        this.A = 0;
        this.B = bx0;
        this.C = zi0;
        this.D = dx0;
        this.E = jn0;
        super(1);
    }

    public A3(Object object0, Object object1, Object object2, Object object3, int v) {
        this.A = v;
        this.B = object0;
        this.C = object1;
        this.D = object2;
        this.E = object3;
        super(1);
    }

    @Override  // bj
    public final Object n(Object object0) {
        int v9;
        switch(this.A) {
            case 0: {
                Re re0 = (Re)object0;
                ((Bx)this.B).J.addView(((Bx)this.B), ((Bx)this.B).K);
                ((Bx)this.B).i(((Zi)this.C), ((Dx)this.D), ((jn)this.E));
                return new m1(3, ((Bx)this.B));
            }
            case 1: {
                p4 p40 = (p4)this.B;
                cl.S(((F4)object0), p40.c);
                Object object2 = p40.c(((F4)object0).e.getValue());
                boolean z = Jk.j(object2, ((F4)object0).e.getValue());
                bj bj0 = (bj)this.D;
                if(!z) {
                    p40.c.A.setValue(object2);
                    ((H4)this.C).A.setValue(object2);
                    if(bj0 != null) {
                        bj0.n(p40);
                    }
                    ((F4)object0).i.setValue(Boolean.FALSE);
                    ((Zi)((F4)object0).d).c();
                    ((Wy)this.E).z = true;
                    return PJ.a;
                }
                if(bj0 != null) {
                    bj0.n(p40);
                }
                return PJ.a;
            }
            case 2: {
                Re re1 = (Re)object0;
                eI eI0 = (eI)this.B;
                if(eI0 != null) {
                    VH vH0 = (VH)this.C;
                    if(vH0.b()) {
                        az az0 = new az();  // initializer: Ljava/lang/Object;-><init>()V
                        d4 d40 = new d4(vH0.d, vH0.t, az0, 16);
                        eI0.a.d = true;
                        eI0.a.g = (ZH)this.D;
                        eI0.a.h = (Rk)this.E;
                        eI0.a.e = d40;
                        eI0.a.f = vH0.u;
                        eI0.a.a(fI.z);
                        iI iI0 = new iI(eI0, eI0.a);
                        eI0.b.set(iI0);
                        az0.z = iI0;
                        vH0.e = iI0;
                    }
                }
                return new B3(1);
            }
            case 3: {
                float f1 = ((Number)((F4)object0).e.getValue()).floatValue() - ((Xy)this.B).z;
                float f2 = ((OB)this.C).a(f1);
                ((Xy)this.B).z = ((Number)((F4)object0).e.getValue()).floatValue();
                ((Xy)this.D).z = ((Number)((F4)object0).a.b.n(((F4)object0).f)).floatValue();
                if(Math.abs(f1 - f2) > 0.5f) {
                    ((F4)object0).i.setValue(Boolean.FALSE);
                    ((Zi)((F4)object0).d).c();
                }
                ((Pd)this.E).getClass();
                return PJ.a;
            }
            default: {
                long v = ((Number)object0).longValue();
                YE yE0 = (YE)((Ws)this.B).getValue();
                long v1 = yE0 == null ? v : ((Number)yE0.getValue()).longValue();
                nl nl0 = (nl)this.C;
                int v2 = Long.compare(nl0.c, 0x8000000000000000L);
                bt bt0 = nl0.a;
                Ec ec0 = (Ec)this.E;
                int v3 = 0;
                Xy xy0 = (Xy)this.D;
                if(v2 == 0 || xy0.z != cl.A(ec0.k())) {
                    nl0.c = v;
                    int v4 = bt0.B;
                    if(v4 > 0) {
                        Object[] arr_object = bt0.z;
                        int v5 = 0;
                        while(true) {
                            ((kl)arr_object[v5]).F = true;
                            ++v5;
                            if(v5 >= v4) {
                                break;
                            }
                        }
                    }
                    xy0.z = cl.A(ec0.k());
                }
                float f = xy0.z;
                if(f == 0.0f) {
                    int v6 = bt0.B;
                    if(v6 > 0) {
                        Object[] arr_object1 = bt0.z;
                        do {
                            kl kl0 = (kl)arr_object1[v3];
                            kl0.C.setValue(kl0.D.d);
                            kl0.F = true;
                            ++v3;
                        }
                        while(v3 < v6);
                        return PJ.a;
                    }
                }
                else {
                    long v7 = (long)(((float)(v1 - nl0.c)) / f);
                    int v8 = bt0.B;
                    if(v8 > 0) {
                        Object[] arr_object2 = bt0.z;
                        v9 = 1;
                        int v10 = 0;
                        do {
                            kl kl1 = (kl)arr_object2[v10];
                            if(!kl1.E) {
                                kl1.H.b.setValue(Boolean.FALSE);
                                if(kl1.F) {
                                    kl1.F = false;
                                    kl1.G = v7;
                                }
                                long v11 = v7 - kl1.G;
                                Object object1 = kl1.D.b(v11);
                                kl1.C.setValue(object1);
                                kl1.E = kl1.D.f(v11);
                            }
                            if(!kl1.E) {
                                v9 = 0;
                            }
                            ++v10;
                        }
                        while(v10 < v8);
                    }
                    else {
                        v9 = 1;
                    }
                    nl0.d.setValue(Boolean.valueOf(((boolean)(v9 ^ 1))));
                }
                return PJ.a;
            }
        }
    }
}

