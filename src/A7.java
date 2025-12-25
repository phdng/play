public final class A7 extends XF implements dj {
    public int D;
    public final p4 E;
    public final float F;
    public final boolean G;
    public final B7 H;
    public final Rl I;

    public A7(p4 p40, float f, boolean z, B7 b70, Rl rl0, Pb pb0) {
        this.E = p40;
        this.F = f;
        this.G = z;
        this.H = b70;
        this.I = rl0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new A7(this.E, this.F, this.G, this.H, this.I, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Ix ix0;
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                p4 p40 = this.E;
                float f = ((ff)p40.e.getValue()).z;
                float f1 = this.F;
                if(!ff.a(f, f1)) {
                    if(this.G) {
                        float f2 = ((ff)p40.e.getValue()).z;
                        B7 b70 = this.H;
                        if(ff.a(f2, b70.b)) {
                            ix0 = new Ix(Wt.b);
                        }
                        else if(ff.a(f2, b70.d)) {
                            ix0 = new hk();  // initializer: Ljava/lang/Object;-><init>()V
                        }
                        else if(ff.a(f2, b70.c)) {
                            ix0 = new hi();  // initializer: Ljava/lang/Object;-><init>()V
                        }
                        else {
                            ix0 = null;
                        }
                        this.D = 2;
                        if(jg.a(p40, f1, ix0, this.I, this) == fc0) {
                            return fc0;
                        }
                    }
                    else {
                        ff ff0 = new ff(f1);
                        this.D = 1;
                        if(p40.e(this, ff0) == fc0) {
                            return fc0;
                        }
                    }
                }
                return PJ.a;
            }
            case 1: 
            case 2: {
                Lk.M0(object0);
                return PJ.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((A7)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

