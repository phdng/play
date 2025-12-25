public final class H8 extends XF implements dj {
    public int D;
    public Object E;
    public final I8 F;
    public final Th G;

    public H8(I8 i80, Th th0, Pb pb0) {
        this.F = i80;
        this.G = th0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        Pb pb1 = new H8(this.F, this.G, pb0);
        pb1.E = object0;
        return pb1;
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                Ec ec0 = (Ec)this.E;
                G8 g80 = new G8(new az(), ec0, this.F, this.G);  // initializer: Ljava/lang/Object;-><init>()V
                this.D = 1;
                return this.F.C.b(g80, this) == fc0 ? fc0 : PJ.a;
            }
            case 1: {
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
        return ((H8)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

