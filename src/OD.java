import java.util.concurrent.CancellationException;

public final class Od extends XF implements dj {
    public Xy D;
    public H4 E;
    public int F;
    public final float G;
    public final Pd H;
    public final OB I;

    public Od(float f, Pd pd0, OB oB0, Pb pb0) {
        this.G = f;
        this.H = pd0;
        this.I = oB0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Od(this.G, this.H, this.I, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Xy xy2;
        H4 h42;
        PJ pJ0;
        H4 h41;
        float f;
        Fc fc0 = Fc.z;
        switch(this.F) {
            case 0: {
                Lk.M0(object0);
                f = this.G;
                if(Math.abs(f) > 1.0f) {
                    Xy xy0 = new Xy();  // initializer: Ljava/lang/Object;-><init>()V
                    xy0.z = f;
                    Xy xy1 = new Xy();  // initializer: Ljava/lang/Object;-><init>()V
                    I4 i40 = new I4(f);
                    H4 h40 = new H4(iK.a, 0.0f, i40, 0x8000000000000000L, 0x8000000000000000L, false);
                    try {
                        Hd hd0 = this.H.a;
                        A3 a30 = new A3(xy1, this.I, xy0, this.H, 3);
                        this.D = xy0;
                        this.E = h40;
                        this.F = 1;
                        Object object1 = h40.A.getValue();
                        h41 = h40;
                        pJ0 = cl.l(h40, new Gd(hd0, iK.a, object1, h40.B), 0x8000000000000000L, a30, this);
                        if(pJ0 != fc0) {
                            pJ0 = PJ.a;
                        }
                    }
                    catch(CancellationException unused_ex) {
                        h42 = h41;
                        xy2 = xy0;
                        xy2.z = ((Number)h42.z.b.n(h42.B)).floatValue();
                        f = xy2.z;
                        break;
                    }
                    return pJ0 == fc0 ? fc0 : new Float(xy0.z);
                }
                break;
            }
            case 1: {
                try {
                    h42 = this.E;
                    xy2 = this.D;
                    Lk.M0(object0);
                    f = xy2.z;
                    break;
                }
                catch(CancellationException unused_ex) {
                }
                xy2.z = ((Number)h42.z.b.n(h42.B)).floatValue();
                f = xy2.z;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return new Float(f);
    }

    @Override  // dj
    public final Object k(Object object0, Object object1) {
        return ((Od)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

