import java.util.ArrayList;

public final class Kx extends XF implements dj {
    public int D;
    public final Ns E;
    public final Ws F;

    public Kx(Ns ns0, Ws ws0, Pb pb0) {
        this.E = ns0;
        this.F = ws0;
        super(2, pb0);
    }

    @Override  // e6
    public final Pb b(Pb pb0, Object object0) {
        return new Kx(this.E, this.F, pb0);
    }

    @Override  // e6
    public final Object f(Object object0) {
        Fc fc0 = Fc.z;
        switch(this.D) {
            case 0: {
                Lk.M0(object0);
                ji ji0 = new ji(new ArrayList(), this.F, 2);
                this.D = 1;
                jD.k(this.E.a, ji0, this);
                return fc0;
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
        return ((Kx)this.b(((Pb)object1), ((Ec)object0))).f(PJ.a);
    }
}

